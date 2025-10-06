package com.applovin.impl.sdk;

import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinUserSegment;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.sdk.h */
/* loaded from: classes.dex */
class C1754h implements AppLovinUserSegment {
    private String name;

    C1754h() {
    }

    @Override // com.applovin.sdk.AppLovinUserSegment
    public void setName(String str) {
        if (str != null) {
            if (str.length() > 32) {
                C1820x.m10024H("AppLovinUserSegment", "Setting name greater than 32 characters: " + str);
            }
            if (!StringUtils.isAlphaNumeric(str)) {
                C1820x.m10024H("AppLovinUserSegment", "Setting name that is not alphanumeric: " + str);
            }
        }
        this.name = str;
    }

    @Override // com.applovin.sdk.AppLovinUserSegment
    public String getName() {
        return this.name;
    }

    public String toString() {
        return "AppLovinUserSegment{name=" + getName() + AbstractJsonLexerKt.END_OBJ;
    }
}
