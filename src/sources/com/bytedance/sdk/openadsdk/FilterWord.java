package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FilterWord {

    /* renamed from: a */
    private String f8852a;

    /* renamed from: b */
    private String f8853b;

    /* renamed from: c */
    private boolean f8854c;

    /* renamed from: d */
    private List<FilterWord> f8855d;

    public FilterWord(String str, String str2) {
        this.f8852a = str;
        this.f8853b = str2;
    }

    public FilterWord() {
    }

    public String getId() {
        return this.f8852a;
    }

    public void setId(String str) {
        this.f8852a = str;
    }

    public String getName() {
        return this.f8853b;
    }

    public void setName(String str) {
        this.f8853b = str;
    }

    public boolean getIsSelected() {
        return this.f8854c;
    }

    public void setIsSelected(boolean z) {
        this.f8854c = z;
    }

    public List<FilterWord> getOptions() {
        return this.f8855d;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.f8855d == null) {
            this.f8855d = new ArrayList();
        }
        this.f8855d.add(filterWord);
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.f8852a) || TextUtils.isEmpty(this.f8853b)) ? false : true;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.f8855d;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
