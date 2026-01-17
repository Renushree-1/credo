package com.credo.platform.common.security;

public class RequestContext {

    private static final ThreadLocal<String> USER = new ThreadLocal<>();
    private static final ThreadLocal<String> ROLE = new ThreadLocal<>();

    public static void setUser(String user) {
        USER.set(user);
    }

    public static void setRole(String role) {
        ROLE.set(role);
    }

    public static String getUser() {
        return USER.get();
    }

    public static String getRole() {
        return ROLE.get();
    }

    public static void clear() {
        USER.remove();
        ROLE.remove();
    }
}
