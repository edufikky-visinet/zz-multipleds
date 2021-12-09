package com.dhasatra.multipleds.entity.va;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter @Setter @NoArgsConstructor
public class MerchantId implements Serializable
{
	private static final long serialVersionUID = -7459870337520979795L;

	@Column(name = "id")
    private String id;
	
	@Column(name = "client")
    private String clientId;

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MerchantId mid = (MerchantId) o;
        return id.equals(mid.id) && clientId.equals(mid.clientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, clientId);
    }
    
}