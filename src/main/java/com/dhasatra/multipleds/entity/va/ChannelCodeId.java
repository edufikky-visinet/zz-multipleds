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
public class ChannelCodeId implements Serializable
{
	private static final long serialVersionUID = -7459870337520979795L;
	
	@Column(name = "code")
    private String code;

	@Column(name = "partner")
    private String partnerName;	

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChannelCodeId id = (ChannelCodeId) o;
        return code.equals(id.code) && partnerName.equals(id.partnerName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, partnerName);
    }
    
}