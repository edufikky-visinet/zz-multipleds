package com.dhasatra.multipleds.entity.cl;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter @Setter
public class IpWhiteListId implements Serializable
{
	private static final long serialVersionUID = -162933594191875038L;

	@Column(name = "client")
	private String clientId;
    
	@Column(name = "ipaddress")
	private String ipAddress;
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IpWhiteListId id = (IpWhiteListId) o;
        return clientId.equals(id.clientId) && ipAddress.equals(id.ipAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId, ipAddress);
    }

}