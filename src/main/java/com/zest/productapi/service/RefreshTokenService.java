package com.zest.productapi.service;

import com.zest.productapi.entity.RefreshToken;
import com.zest.productapi.entity.User;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(User user);

    RefreshToken verifyExpiration(RefreshToken token);

    void deleteByUser(User user);
}
