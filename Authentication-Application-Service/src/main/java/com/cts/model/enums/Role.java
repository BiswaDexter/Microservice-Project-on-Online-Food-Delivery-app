package com.cts.model.enums;

/**
 * Enumeration of user roles in the system.
 * <p>
 * Used for role-based access control (RBAC).
 * </p>
 * 
 * @author CTS
 * @version 1.0
 * @since 2026-01-07
 */
public enum Role {
    
    /** Regular customer role. */
    CUSTOMER,
    
    /** Restaurant owner/manager role. */
    RESTAURANT_OWNER,
    
    /** Delivery personnel role. */
    DELIVERY_AGENT,
    
    /** System administrator role. */
    ADMIN
}
