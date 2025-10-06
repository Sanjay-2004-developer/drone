package com.mbridge.msdk.mbsignalcommon.mraid;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* compiled from: IMraidSignalCommunication.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.b */
/* loaded from: classes3.dex */
public interface InterfaceC7871b {
    void close();

    void expand(String str, boolean z);

    CampaignEx getMraidCampaign();

    void open(String str);

    void unload();

    void useCustomClose(boolean z);
}
