/*
 * protocols: org.nrg.xnat.protocol.services.ProtocolService
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.xnat.protocol.services;

import org.nrg.framework.orm.hibernate.BaseHibernateService;
import org.nrg.xft.security.UserI;
import org.nrg.xnat.protocol.entities.ProjectProtocol;
import org.nrg.xnat.protocol.entities.Protocol;

import java.util.List;

public interface ProtocolService extends BaseHibernateService<Protocol> {

     Protocol getProtocolById(Long protocolId);
     Protocol getProtocolByIdAndVersion(Long protocolId, Integer version);
     Protocol deleteProtocol(Long protocolId);
     List<Protocol> getProtocolHistory(Long protocolId);
     Integer getMaxProtocolVersion(Long protocolId);
     List<Protocol> getAvailableProtocols(UserI user);
     Protocol storeProtocol(Protocol protocol, UserI user);
     List<ProjectProtocol> getProjectsUsingProtocol(Long protocolId, UserI user);

}
