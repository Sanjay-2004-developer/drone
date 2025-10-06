package com.applovin.impl.sdk.network;

import android.text.TextUtils;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1789t;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.g */
/* loaded from: classes.dex */
public class C1781g extends AbstractRunnableC1729d {
    private final C1780f aIl;
    private AtomicBoolean aIm;
    private boolean aIn;
    private final C1820x logger;

    C1781g(C1780f c1780f, C1760n c1760n) {
        super("PersistentPostbackQueueSaveTask", c1760n);
        this.aIm = new AtomicBoolean();
        this.aIn = false;
        this.aIl = c1780f;
        this.logger = c1760n.m9105BN();
    }

    @Override // java.lang.Runnable
    public void run() {
        m9336J(this.aIl.m9332Ir());
    }

    /* renamed from: gJ */
    public List<C1782h> m9337gJ(int i2) {
        ArrayList arrayList = new ArrayList();
        C1789t m9140Cc = this.sdk.m9140Cc();
        if (!m9140Cc.m9597c("persistent_postback_cache.json", C1760n.getApplicationContext())) {
            C1820x.m10024H("PersistentPostbackQueueSaveTask", "Postbacks queue file does not exist.");
            return arrayList;
        }
        String m9590a = m9140Cc.m9590a(m9140Cc.m9586a("persistent_postback_cache.json", C1760n.getApplicationContext()));
        if (TextUtils.isEmpty(m9590a)) {
            C1820x.m10024H("PersistentPostbackQueueSaveTask", "Postbacks queue file has no content.");
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONObject(m9590a).getJSONArray("pb");
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("PersistentPostbackQueueSaveTask", "Deserializing " + jSONArray.length() + " postback(s)...");
            }
            arrayList.ensureCapacity(Math.max(1, jSONArray.length()));
            Integer num = (Integer) this.sdk.m9165a(C1709b.aNE);
            for (int i3 = 0; i3 < jSONArray.length() && arrayList.size() < i2; i3++) {
                try {
                    C1782h c1782h = new C1782h(jSONArray.getJSONObject(i3), this.sdk);
                    if (c1782h.m9354Iz() < num.intValue()) {
                        arrayList.add(c1782h);
                    } else {
                        C1820x.m10024H("PersistentPostbackQueueSaveTask", "Skipping deserialization because maximum attempt count exceeded for postback: " + c1782h);
                    }
                } catch (Throwable th) {
                    C1820x.m10027e("PersistentPostbackQueueSaveTask", "Unable to deserialize postback from json", th);
                    this.sdk.m9156Cs().m9562d("PersistentPostbackQueueSaveTask", "deserializePostback", th);
                }
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("PersistentPostbackQueueSaveTask", "Successfully loaded postback queue with " + arrayList.size() + " postback(s).");
            }
        } catch (Throwable th2) {
            C1820x.m10027e("PersistentPostbackQueueSaveTask", "Failed to load postback queue", th2);
            this.sdk.m9156Cs().m9562d("PersistentPostbackQueueSaveTask", "deserializePostbackQueue", th2);
        }
        this.aIn = arrayList.isEmpty();
        return arrayList;
    }

    /* renamed from: J */
    private void m9336J(List<C1782h> list) {
        if (!(this.aIn && list.isEmpty()) && this.aIm.compareAndSet(false, true)) {
            JSONArray jSONArray = new JSONArray();
            for (C1782h c1782h : list) {
                try {
                    jSONArray.put(c1782h.m9344IC());
                } catch (Throwable th) {
                    C1820x.m10027e("PersistentPostbackQueueSaveTask", "Unable to serialize postback to JSON: " + c1782h, th);
                    this.sdk.m9156Cs().m9562d("PersistentPostbackQueueSaveTask", "serializePostback", th);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pb", jSONArray);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(jSONObject.toString().getBytes(C7963C.UTF8_NAME));
                C1789t m9140Cc = this.sdk.m9140Cc();
                m9140Cc.m9593a((InputStream) byteArrayInputStream, m9140Cc.m9586a("persistent_postback_cache.json", C1760n.getApplicationContext()), true);
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("PersistentPostbackQueueSaveTask", "Exported postback queue to disk.");
                }
            } catch (Throwable th2) {
                C1820x.m10027e("PersistentPostbackQueueSaveTask", "Unable to export postbacks to disk: " + jSONArray, th2);
                this.sdk.m9156Cs().m9562d("PersistentPostbackQueueSaveTask", "serializePostbackQueue", th2);
            }
            this.aIm.set(false);
        }
    }
}
