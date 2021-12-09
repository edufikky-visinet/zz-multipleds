package com.dhasatra.multipleds.entity;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter @Setter @NoArgsConstructor
public class PartnerErrorId implements Serializable
{
	private static final long serialVersionUID = -1260168704823462533L;

	@Column(name = "partner")
    private String partnerName;
	
	@Column(name = "code")
    private String code;

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PartnerErrorId id = (PartnerErrorId) o;
        return partnerName.equals(id.partnerName) && code.equals(id.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(partnerName, code);
    }
    
}