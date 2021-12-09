package com.dhasatra.multipleds.entity.web;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter @Setter @NoArgsConstructor
public class UserPermissionId implements Serializable
{	
	private static final long serialVersionUID = -8607864008536437105L;
    
    @Column(name = "user_")
	private String userName;
	
	@Column(name = "permission")
	private String permissionLabel;
	
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserPermissionId id = (UserPermissionId) o;
        return userName.equals(id.userName) && permissionLabel.equals(id.permissionLabel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, permissionLabel);
    }
    
}