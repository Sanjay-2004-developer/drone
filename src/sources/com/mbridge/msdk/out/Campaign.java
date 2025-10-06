package com.mbridge.msdk.out;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

/* loaded from: classes3.dex */
public class Campaign implements InterfaceC7618c, NoProGuard, Serializable {
    public static final int TYPE_BIG = 3;
    public static final int TYPE_ICON = 2;
    public static final int TYPE_MB = 1;
    private static final long serialVersionUID = 1;
    public String adCall;
    private Drawable bigDrawable;
    private Drawable iconDrawable;
    private OnImageLoadListener mOnImageLoadListener;
    private Object nativead;
    private double rating;
    private String subType;

    /* renamed from: id */
    private String f22143id = "";
    private String packageName = "";
    private String appName = "";
    private String appDesc = "";
    private String size = "";
    private String iconUrl = "";
    private String imageUrl = "";
    private long timestamp = 0;
    private int numberRating = 33333;
    private int type = 1;
    private long creativeId = 0;
    private int adchoiceSizeWidth = 0;
    private int adchoiceSizeHeight = 0;
    private int videoLength = 0;

    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
    public void onFailedLoad(String str, String str2) {
    }

    public Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public Drawable getBigDrawable() {
        return this.bigDrawable;
    }

    public void loadIconUrlAsyncWithBlock(OnImageLoadListener onImageLoadListener) {
        this.mOnImageLoadListener = onImageLoadListener;
        if (TextUtils.isEmpty(getIconUrl())) {
            return;
        }
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(getIconUrl(), this);
    }

    public void loadImageUrlAsyncWithBlock(OnImageLoadListener onImageLoadListener) {
        this.mOnImageLoadListener = onImageLoadListener;
        if (TextUtils.isEmpty(getImageUrl())) {
            return;
        }
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(getImageUrl(), this);
    }

    public void setOnImageLoadListener(OnImageLoadListener onImageLoadListener) {
        this.mOnImageLoadListener = onImageLoadListener;
    }

    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
    public void onSuccessLoad(Bitmap bitmap, String str) {
        if (!TextUtils.isEmpty(getImageUrl()) && getImageUrl().equals(str) && bitmap != null) {
            setBigDrawable(BitmapToDrawable(bitmap));
            OnImageLoadListener onImageLoadListener = this.mOnImageLoadListener;
            if (onImageLoadListener != null) {
                onImageLoadListener.loadSuccess(BitmapToDrawable(bitmap), 3);
            }
        }
        if (TextUtils.isEmpty(getIconUrl()) || getIconUrl() == null || !getIconUrl().equals(str) || bitmap == null) {
            return;
        }
        setIconDrawable(BitmapToDrawable(bitmap));
        OnImageLoadListener onImageLoadListener2 = this.mOnImageLoadListener;
        if (onImageLoadListener2 != null) {
            onImageLoadListener2.loadSuccess(BitmapToDrawable(bitmap), 2);
        }
    }

    public double getRating() {
        return this.rating;
    }

    public void setRating(double d2) {
        this.rating = d2;
    }

    public int getNumberRating() {
        return this.numberRating;
    }

    public void setNumberRating(int i2) {
        if (i2 > 0) {
            this.numberRating = i2;
        }
    }

    public Object getNativead() {
        return this.nativead;
    }

    public void setNativead(Object obj) {
        this.nativead = obj;
    }

    public String getAdCall() {
        return this.adCall;
    }

    public void setAdCall(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.adCall = str;
    }

    public String getId() {
        return this.f22143id;
    }

    public void setId(String str) {
        this.f22143id = str;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getAppName() {
        return this.appName;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public String getAppDesc() {
        return this.appDesc;
    }

    public void setAppDesc(String str) {
        this.appDesc = str;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long j2) {
        this.timestamp = j2;
    }

    public String getSize() {
        return this.size;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public int getAdchoiceSizeWidth() {
        return this.adchoiceSizeWidth;
    }

    public void setAdchoiceSizeWidth(int i2) {
        this.adchoiceSizeWidth = i2;
    }

    public int getAdchoiceSizeHeight() {
        return this.adchoiceSizeHeight;
    }

    public void setAdchoiceSizeHeight(int i2) {
        this.adchoiceSizeHeight = i2;
    }

    public String getSubType() {
        return this.subType;
    }

    public void setSubType(String str) {
        this.subType = str;
    }

    private Drawable BitmapToDrawable(Bitmap bitmap) {
        return new BitmapDrawable(bitmap);
    }

    public void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
    }

    public void setBigDrawable(Drawable drawable) {
        this.bigDrawable = drawable;
    }

    public void setVideoLength(int i2) {
        this.videoLength = i2;
    }

    public int getVideoLength() {
        return this.videoLength;
    }

    public long getCreativeId() {
        return this.creativeId;
    }

    public void setCreativeId(long j2) {
        this.creativeId = j2;
    }
}
