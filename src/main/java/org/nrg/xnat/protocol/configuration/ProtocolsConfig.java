/*
 * protocols: org.nrg.xnat.protocol.configuration.ProtocolsConfig
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.xnat.protocol.configuration;

import groovy.util.logging.Slf4j;
import org.nrg.framework.annotations.XnatPlugin;
import org.nrg.xnat.protocol.components.VisitNotifications;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.config.TriggerTask;
import org.springframework.scheduling.support.CronTrigger;


@XnatPlugin(value = "protocolsV2",
		name = "protocolsV2",
		description = "Visit and Protocols Plugin",
        entityPackages = {"org.nrg.xnat.protocol.entities", "org.nrg.xnat.protocol.entities.subentities"},
        logConfigurationFile = "META-INF/resources/protocols-logback.xml"
)
@ComponentScan({"org.nrg.xnat.protocol.daos",
				"org.nrg.xnat.protocol.services",
				"org.nrg.xnat.protocol.components",
				"org.nrg.xnat.protocol.api"})

@Slf4j
@EnableScheduling
public class ProtocolsConfig {

	@Bean
	//Send  email notifications every 1st and 15th at 05:00 hours every month
	public TriggerTask protocolNotificationEmailsTask(final VisitNotifications visitNotifications) {
		log.debug("Initializing Visit Notifications TriggerTask:  " + visitNotifications);
		return new TriggerTask(visitNotifications, new CronTrigger("0 0 5 1,15 * ?"));
	}


	private static final Logger log = LoggerFactory.getLogger(ProtocolsConfig.class);

}
