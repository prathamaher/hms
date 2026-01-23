package com.hms.backend.entities;

import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity // mandatory cls level annotation
@Table(name = "users") // to declare table name
/*
 * To override the inherited column names in the sub class entities - id - name
 * of the inherited prop column - used to sepcify the col name
 */
@AttributeOverride(name = "id", column = @Column(name = "user_id"))
//Lombok annotations
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = { "password", "image" })
public class User extends BaseEntity /* implements UserDetails */ {

	@Column(name = "first_name", length = 30) // to declare varchar size
	private String firstName;
	@Column(name = "last_name", length = 30) // to declare varchar size
	private String lastName;
	/*
	 * In case of java.util.Date , Calendar ... - @Temporal
	 */
	private LocalDate dob;
	@Column(length = 50, unique = true) // add unique constraint
	private String email;
	@Column(length = 400, nullable = false) // varchar(400), NOT NULL constraint
	private String password;
	@Column(length = 14, unique = true)
//	@Transient //skip from persistence -no col generation
//	private String confirmPassword;
	private String phone;

	@Enumerated(EnumType.STRING) // col type - enum | varchar : enum constants
	@Column(name = "user_role")
	private Role role;
	@Lob // longblob : mysql
	private byte[] image;

	public User(String firstName, String lastName, LocalDate dob, String email, String password, String phone,
			int regAmount) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.dob = dob;
		this.email = email;
		this.password = password;
		this.phone = phone;
	}
	// implement methods of UserDetails i/f
	/*
	 * @Override public Collection<? extends GrantedAuthority> getAuthorities() { //
	 * TODO Auto-generated method stub return List.of(new
	 * SimpleGrantedAuthority(this.userRole.name())); }
	 * 
	 * @Override public String getUsername() { // TODO Auto-generated method stub
	 * return this.email; }
	 */

}
