# Visits & Protocols Plugin for XNAT (Java 21 / XNAT 1.10 fork)

The Visits & Protocols (V&P) plugin lets XNAT project owners define study **protocols** (scheduled
visits and the experiments expected at each one) and then track **visits** for each subject against them.

This is a fork of the plugin developed by the Neuroinformatics Research Group at Washington University
School of Medicine under the ELN grant. It is based on the 2023 `xnatx/eln-protocols` master on Bitbucket
(plugin version 1.0.30, written for XNAT 1.8.5 / Java 8) and has been ported to build and run on
**Java 21** and **XNAT 1.10.x**.

- Upstream (older, XNAT 1.7): https://github.com/NrgXnat/protocols
- Upstream (newer, XNAT 1.8): https://bitbucket.org/xnatx/eln-protocols

## Compatibility

| Component | Version |
|---|---|
| Java | 21 |
| Gradle | 9.4.1 (wrapper included) |
| XNAT | 1.10.x (built against the 1.10.1 platform BOM, run on 1.10.3) |

It has not been tested against other XNAT versions.

## Building

```bash
./gradlew jar
```

The plugin jar is written to `build/libs/protocols-<version>.jar`. The first build downloads dependencies
from Maven Central and the NRG Artifactory (`nrgxnat.jfrog.io`), so it needs network access.
The jar contains only the plugin; XNAT supplies all other libraries at runtime.

## Installing

1. Copy the jar into the XNAT **plugins** directory (for example `/opt/xnat/home/plugins/`).
2. Restart Tomcat (XNAT only loads plugins at startup).
3. Check that `logs/protocols.log` appears in the XNAT home directory and that `application.log` and
   Tomcat's `catalina.out` show no errors.
4. Sign in as an administrator and open **Tools -> Manage Protocols**.

To remove the plugin, delete the jar and restart Tomcat. The plugin's database tables
(`xhbm_protocol`, `xhbm_visit_type`, `xhbm_project_protocol`, `xhbm_protocol_exception`,
`xhbm_protocol_lineage`) are left in place.

## Who can do what

- **Site administrators** and users with the XNAT **Privileged** role can create, edit, delete and import
  protocols and assign them to any project. They are not limited by a protocol's user whitelist.
- **Project owners** can manage the protocol assigned to their project and its visits.
- Other users see protocol and visit information according to XNAT's normal project permissions.

The Privileged-role check is in `ProtocolPermissions.isAdminOrPrivileged()` and in the Velocity templates.

## Where things appear

- **Tools -> Manage Protocols**: create, edit and import protocols.
- Project page: a **Protocol** tab and a **Manage Protocols** action (project owners, administrators and
  Privileged users).
- Subject page: a **Visits** tab showing expected and completed visits.

## Changes in this fork

- Build rewritten for Gradle 9 / Java 21 against the XNAT 1.10 platform; log4j 1.x and Groovy `@Slf4j`
  replaced with slf4j.
- AngularJS 1.8.2, angular-resource 1.8.2, UI-Bootstrap 2.5.6 and Bootstrap 3.3.2 / 4.5.2 are **bundled**
  under `scripts/protocols/lib` and `style/lib` instead of being loaded from CDNs. XNAT sends a
  Content-Security-Policy of `script-src 'self'`, which blocks CDN scripts and left the pages broken.
- The "reload if Angular did not initialize" fallback is limited to two attempts instead of looping.
- Removed the non-functional module build-info footer from the Manage Protocols page.
- Added the Privileged-role permission described above.

## Known limitations

- Only partly tested on XNAT 1.10.3. The Manage Protocols page loads. Creating and saving protocols,
  visit workflows, notification emails and the Privileged-role permissions have not been verified end to end.
- The visit-notification job runs on the 1st and 15th of each month at 05:00 (see `ProtocolsConfig`).
- Operations that call XNAT's own `canEdit` on experiments are decided by XNAT, not by this plugin.
- In `ProjExpSubtype` and `ProtocolVisitSubjectHelper`, the "unexpected experiment" check reads
  `isOwner(project) || !isSiteAdmin(user)`, which looks like an upstream typo. It is kept as-is for now.

## Documentation

The upstream documentation was written for earlier XNAT versions. Screens and some details differ, but the
concepts are the same:

- Protocol management: https://wiki.xnat.org/pages/viewpage.action?pageId=21037137
- Subject visit workflow: https://wiki.xnat.org/pages/viewpage.action?pageId=21495813
- 2016 XNAT Workshop presentation: https://docs.google.com/presentation/d/1Vkc3hSc76spnuYlXJcaNimP1r-_0MKeWIIrsKpbnGc8/edit?usp=sharing

## License

Simplified BSD (2-clause). Copyright (c) 2017, Washington University School of Medicine. See `LICENSE.txt`.
Bundled third-party libraries (AngularJS, UI-Bootstrap, Bootstrap) are MIT licensed.
