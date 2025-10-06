package com.mbridge.msdk.out;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.mbridge.msdk.advanced.p306b.C7322c;
import com.mbridge.msdk.foundation.tools.C7717af;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBNativeAdvancedHandler {
    private C7322c nativeAdvancedProvider;
    private String unitId;

    public MBNativeAdvancedHandler(Activity activity, String str, String str2) {
        this.unitId = str2;
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        this.nativeAdvancedProvider = new C7322c(str, str2, activity);
    }

    public String getCreativeIdWithUnitId() {
        C7322c c7322c = this.nativeAdvancedProvider;
        return c7322c != null ? c7322c.m24119e() : "";
    }

    /* renamed from: com.mbridge.msdk.out.MBNativeAdvancedHandler$1 */
    static /* synthetic */ class C79341 {
        static final /* synthetic */ int[] $SwitchMap$com$mbridge$msdk$out$MBMultiStateEnum;

        static {
            int[] iArr = new int[MBMultiStateEnum.values().length];
            $SwitchMap$com$mbridge$msdk$out$MBMultiStateEnum = iArr;
            try {
                iArr[MBMultiStateEnum.negative.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mbridge$msdk$out$MBMultiStateEnum[MBMultiStateEnum.positive.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mbridge$msdk$out$MBMultiStateEnum[MBMultiStateEnum.undefined.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void setCloseButtonState(MBMultiStateEnum mBMultiStateEnum) {
        int i2 = C79341.$SwitchMap$com$mbridge$msdk$out$MBMultiStateEnum[mBMultiStateEnum.ordinal()];
        int i3 = 1;
        if (i2 == 1) {
            i3 = 0;
        } else if (i2 != 2) {
            i3 = -1;
        }
        this.nativeAdvancedProvider.m24102a(i3);
    }

    public void setNativeViewSize(int i2, int i3) {
        this.nativeAdvancedProvider.m24103a(i3, i2);
    }

    public void setViewElementStyle(JSONObject jSONObject) {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24107a(jSONObject);
        }
    }

    public void setAdListener(NativeAdvancedAdListener nativeAdvancedAdListener) {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24105a(nativeAdvancedAdListener);
        }
    }

    public String getRequestId() {
        C7322c c7322c = this.nativeAdvancedProvider;
        return c7322c != null ? c7322c.m24116d() : "";
    }

    public void load() {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24112b("");
        }
    }

    public void loadByToken(String str) {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24106a(str);
        }
    }

    public boolean isReady() {
        return isReady("");
    }

    public boolean isReady(String str) {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            return c7322c.m24115c(str);
        }
        return false;
    }

    public void autoLoopPlay(int i2) {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24114c(i2);
        }
    }

    public void setPlayMuteState(int i2) {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24111b(i2);
        }
    }

    public void onResume() {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24118d(3);
        }
    }

    public void onPause() {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24120e(3);
        }
    }

    public void release() {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            c7322c.m24121f();
        }
    }

    public ViewGroup getAdViewGroup() {
        C7322c c7322c = this.nativeAdvancedProvider;
        if (c7322c != null) {
            return c7322c.m24110b();
        }
        return null;
    }
}
