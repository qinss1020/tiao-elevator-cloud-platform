package com.tiaokeji.common.security.context;

import com.tiaokeji.common.security.domain.AuthClient;

public class ClientContextHolder {
    private static final ThreadLocal<AuthClient> HOLDER = new ThreadLocal<>();

    public static void set(AuthClient client) {
        HOLDER.set(client);
    }

    public static AuthClient get() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
    }


}
