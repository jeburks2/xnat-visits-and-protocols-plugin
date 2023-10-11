package org.nrg.xnat.protocol.components;

import groovy.util.logging.Slf4j;
import org.nrg.framework.task.XnatTask;
import org.nrg.framework.task.services.XnatTaskService;
import org.nrg.xdat.XDAT;
import org.nrg.xdat.om.XnatPvisitdata;
import org.nrg.xdat.security.helpers.Users;
import org.nrg.xft.security.UserI;
import org.nrg.xnat.protocol.services.ProtocolSchedulerService;
import org.nrg.xnat.protocol.services.ProtocolService;
import org.nrg.xnat.task.AbstractXnatTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@XnatTask(taskId = "VisitNotifications", description = "Visit Notifier", defaultExecutionResolver = "SingleNodeExecutionResolver")
@Slf4j
public class VisitNotifications extends AbstractXnatTask {

    @Autowired
    public VisitNotifications(final ProtocolSchedulerService schedulerService, final ProtocolService protocolService, final XnatTaskService taskService, final JdbcTemplate jdbcTemplate) {
        super(taskService, false, null, jdbcTemplate);
        _schedulerService = schedulerService;
    }

    @Override
    protected void runTask() {
        UserI user = getUser();
        if (user == null) {
            return;
        }
        final List<XnatPvisitdata> impendings = _schedulerService.findVisitsNearScheduling(user);
        if (logger.isDebugEnabled()) {
            logger.debug("Found {} visits with impending scheduling windows.", impendings.size());
        }
        final List<XnatPvisitdata> exceptions = _schedulerService.findVisitsNearException(user);
        if (logger.isDebugEnabled()) {
            logger.debug("Found {} visits with impending exception deadlines.", exceptions.size());
        }

    }

    private UserI getUser() {
        String adminEmail = XDAT.getSiteConfigPreferences().getAdminEmail();
        List<UserI> users = (List<UserI>) Users.getUsersByEmail(adminEmail);
        if (null == users || users.size() < 1) {
            return null;
        }
        UserI adminUser = users.get(0);
        return adminUser;
    }

    private ProtocolSchedulerService _schedulerService;

    private static final Logger logger = LoggerFactory.getLogger(VisitNotifications.class);

}
