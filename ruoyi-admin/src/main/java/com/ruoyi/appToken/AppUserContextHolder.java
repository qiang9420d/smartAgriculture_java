package com.ruoyi.appToken;

import com.ruoyi.system.domain.BusUser;

public class AppUserContextHolder {

    private static final ThreadLocal<BusUser> CONTEXT = new ThreadLocal<>();

    public static void setUser(BusUser user) {
        CONTEXT.set(user);
    }

    public static BusUser getUser() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove(); // 👈 关键！避免内存泄漏
    }
}
