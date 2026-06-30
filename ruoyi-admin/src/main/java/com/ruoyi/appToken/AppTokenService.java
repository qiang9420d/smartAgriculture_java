package com.ruoyi.appToken;

import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.system.domain.BusUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class AppTokenService {

    @Autowired
    private RedisCache redisCache;

   // private static final String APP_LOGIN_TOKEN_KEY = "AppUserLogin_tokens:";

    /**
     * 生成 Token 并存入 Redis
     */
    public String generateToken(BusUser user) {
        String token = UUID.randomUUID().toString(); // 或 UUID.randomUUID().toString()
        String key =   CacheConstants.APP_LOGIN_TOKENS+token;
        String key_2 =   CacheConstants.APP_LOGIN_TOKENS+user.getId();
        // 设置过期时间，例如 7 天
        redisCache.setCacheObject(key, user, 7, TimeUnit.DAYS);
        redisCache.setCacheObject(key_2, token, 7, TimeUnit.DAYS);
        return token;
    }

    /**
     * 根据 Token 获取用户
     */
    public BusUser getUserByToken(String token) {
        if (StringUtils.isBlank(token)) return null;
        String key = CacheConstants.APP_LOGIN_TOKENS+token;
        return redisCache.getCacheObject(key);
    }

    /**
     * 删除 Token（退出登录）
     */
    public void removeToken(String token) {
        if (StringUtils.isNotBlank(token)) {
            redisCache.deleteObject(CacheConstants.APP_LOGIN_TOKENS+token);
        }
    }
    public  void RemoveTokenByUserId(String userId) {
        // 1. 查找该用户是否已有 Token
        String oldToken = redisCache.getCacheObject(CacheConstants.APP_LOGIN_TOKENS + userId);
        if (StringUtils.isNotBlank(oldToken)) {
            // 2. 删除旧token
            redisCache.deleteObject(CacheConstants.APP_LOGIN_TOKENS + oldToken);
            redisCache.deleteObject(CacheConstants.APP_LOGIN_TOKENS + userId);
        }
    }
}