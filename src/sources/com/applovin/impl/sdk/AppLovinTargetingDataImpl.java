package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdContentRating;
import com.applovin.sdk.AppLovinGender;
import com.applovin.sdk.AppLovinTargetingData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AppLovinTargetingDataImpl implements AppLovinTargetingData {
    private final Map<String, String> azT = new HashMap();
    private final Object azU = new Object();
    private Integer azV = null;
    private AppLovinGender azW = null;
    private AppLovinAdContentRating azX = null;
    private String azY = null;
    private String azZ = null;
    private List<String> aoI = null;
    private List<String> aAa = null;

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setYearOfBirth(Integer num) {
        m8404y("year_of_birth", num == null ? null : Integer.toString(num.intValue()));
        this.azV = num;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public Integer getYearOfBirth() {
        return this.azV;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setGender(AppLovinGender appLovinGender) {
        String str;
        if (appLovinGender != null) {
            if (appLovinGender == AppLovinGender.FEMALE) {
                str = "F";
            } else if (appLovinGender == AppLovinGender.MALE) {
                str = "M";
            } else if (appLovinGender == AppLovinGender.OTHER) {
                str = "O";
            }
            m8404y("gender", str);
            this.azW = appLovinGender;
        }
        str = null;
        m8404y("gender", str);
        this.azW = appLovinGender;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public AppLovinGender getGender() {
        return this.azW;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setMaximumAdContentRating(AppLovinAdContentRating appLovinAdContentRating) {
        m8404y("maximum_ad_content_rating", (appLovinAdContentRating == null || appLovinAdContentRating == AppLovinAdContentRating.NONE) ? null : Integer.toString(appLovinAdContentRating.ordinal()));
        this.azX = appLovinAdContentRating;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public AppLovinAdContentRating getMaximumAdContentRating() {
        return this.azX;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setEmail(String str) {
        m8404y("email", str != null ? StringUtils.toFullSHA1Hash(str.toLowerCase().trim()) : str);
        this.azY = str;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public String getEmail() {
        return this.azY;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setPhoneNumber(String str) {
        m8404y("phone_number", str != null ? StringUtils.toFullSHA1Hash(str.replaceAll("[^0-9]", "")) : str);
        this.azZ = str;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public String getPhoneNumber() {
        return this.azZ;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setKeywords(List<String> list) {
        m8404y("keywords", list == null ? null : CollectionUtils.implode(list, list.size()));
        this.aoI = list;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public List<String> getKeywords() {
        return this.aoI;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setInterests(List<String> list) {
        m8404y("interests", list == null ? null : CollectionUtils.implode(list, list.size()));
        this.aAa = list;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public List<String> getInterests() {
        return this.aAa;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void clearAll() {
        synchronized (this.azU) {
            this.azT.clear();
        }
        this.azV = null;
        this.azW = null;
        this.azX = null;
        this.azY = null;
        this.azZ = null;
        this.aoI = null;
        this.aAa = null;
    }

    public Map<String, String> getAllData() {
        Map<String, String> map;
        synchronized (this.azU) {
            map = CollectionUtils.map(this.azT);
        }
        return map;
    }

    /* renamed from: y */
    private void m8404y(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.azU) {
            if (StringUtils.isValidString(str2)) {
                this.azT.put(str, str2);
            } else {
                this.azT.remove(str);
            }
        }
    }
}
