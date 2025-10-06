package com.applovin.impl.p075b;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1816y;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.b.e */
/* loaded from: classes.dex */
public class C1525e {
    private static final List<String> aXk = Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_WEBM, MimeTypes.VIDEO_H263, "video/x-matroska");
    private final JSONObject aXm;
    private final JSONObject awB;
    private final C1760n sdk;
    private final EnumC1691b source;
    protected List<C1816y> aXl = new ArrayList();
    private final long createdAtMillis = System.currentTimeMillis();

    public C1525e(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, C1760n c1760n) {
        this.sdk = c1760n;
        this.aXm = jSONObject;
        this.awB = jSONObject2;
        this.source = enumC1691b;
    }

    /* renamed from: Mr */
    public int m7188Mr() {
        return this.aXl.size();
    }

    /* renamed from: Ms */
    public List<C1816y> m7189Ms() {
        return this.aXl;
    }

    /* renamed from: Mt */
    public JSONObject m7190Mt() {
        return this.aXm;
    }

    /* renamed from: FR */
    public JSONObject m7186FR() {
        return this.awB;
    }

    public EnumC1691b getSource() {
        return this.source;
    }

    public long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    /* renamed from: Mu */
    public List<String> m7191Mu() {
        List<String> explode = CollectionUtils.explode(JsonUtils.getString(this.aXm, "vast_preferred_video_types", null));
        return !explode.isEmpty() ? explode : aXk;
    }

    /* renamed from: GE */
    public int m7187GE() {
        return AbstractC1812u.m9897U(this.aXm);
    }
}
