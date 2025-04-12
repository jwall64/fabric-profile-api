package dev.jwall64.pflib.impl;

import com.mojang.authlib.GameProfile;

public interface PlayerExtension {

    GameProfile getLoginProfile();

    void setLoginProfile(GameProfile profile);

    void setProfile(GameProfile profile);
}
