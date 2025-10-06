package com.unad.sdk.dto;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class SourceVO implements Serializable {

    /* renamed from: id */
    private String f24989id;
    private int index;
    private int rate;
    private boolean showAfterTimeOut;
    private String source;

    public String getId() {
        return this.f24989id;
    }

    public int getIndex() {
        return this.index;
    }

    public int getRate() {
        return this.rate;
    }

    public String getSource() {
        return this.source;
    }

    public boolean isShowAfterTimeOut() {
        return this.showAfterTimeOut;
    }

    public void setId(String str) {
        this.f24989id = str;
    }

    public void setIndex(int i2) {
        this.index = i2;
    }

    public void setRate(int i2) {
        this.rate = i2;
    }

    public void setShowAfterTimeOut(boolean z) {
        this.showAfterTimeOut = z;
    }

    public void setSource(String str) {
        this.source = str;
    }
}
