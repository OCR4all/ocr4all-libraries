/**
 * File:     Container.java
 * Package:  de.uniwuerzburg.zpd.ocr4all.application.persistence.repository
 *
 * Author:   Herbert Baier (herbert.baier@uni-wuerzburg.de)
 * Date:     24.11.2023
 */
package de.uniwuerzburg.zpd.ocr4all.application.persistence.repository;

import java.util.Date;

import de.uniwuerzburg.zpd.ocr4all.application.persistence.security.SecurityGrantRWS;
import de.uniwuerzburg.zpd.ocr4all.application.persistence.security.SecurityRWSKeyword;

/**
 * Defines containers.
 *
 * @author <a href="mailto:herbert.baier@uni-wuerzburg.de">Herbert Baier</a>
 * @version 1.0
 * @since 1.8
 */
public class Container extends SecurityRWSKeyword {
	/**
	 * The serial version UID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Default constructor for a container.
	 *
	 * @since 1.8
	 */
	public Container() {
		super();
	}

	/**
	 * Creates a container with current created and updated time.
	 *
	 * @param user The user.
	 * @since 1.8
	 */
	public Container(String user) {
		super(user);
	}

	/**
	 * Creates a container.
	 *
	 * @param created     The created time.
	 * @param updated     The updated time. If null, uses the created time.
	 * @param user        The user.
	 * @param name        The name.
	 * @param description The description.
	 * @param security    The security.
	 * @since 1.8
	 */
	public Container(Date created, Date updated, String user, String name, String description, SecurityGrantRWS security) {
		super(created, updated, user, name, description, security);
	}

}
