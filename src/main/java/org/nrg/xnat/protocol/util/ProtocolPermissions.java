package org.nrg.xnat.protocol.util;

import org.nrg.xdat.security.helpers.Roles;
import org.nrg.xft.security.UserI;

/**
 * Central place for the "who may manage protocols" decision.
 * Users with the Privileged role are treated the same as site administrators for all protocol
 * management checks. Project-owner checks elsewhere in the plugin are unchanged.
 */
public final class ProtocolPermissions {
    private ProtocolPermissions() {
    }

    /** True for site administrators and for users holding the XNAT "Privileged" role. */
    public static boolean isAdminOrPrivileged(final UserI user) {
        return user != null && (Roles.isSiteAdmin(user) || Roles.isPrivilegedUser(user));
    }
}
