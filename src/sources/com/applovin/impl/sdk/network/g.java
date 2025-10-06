package com.applovin.impl.sdk.network;

import android.text.TextUtils;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.x;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends com.applovin.impl.sdk.e.d {
    private final f aIl;
    private AtomicBoolean aIm;
    private boolean aIn;
    private final x logger;

    g(f fVar, n nVar) {
        super("PersistentPostbackQueueSaveTask", nVar);
        this.aIm = new AtomicBoolean();
        this.aIn = false;
        this.aIl = fVar;
        this.logger = nVar.BN();
    }

    @Override // java.lang.Runnable
    public void run() {
        J(this.aIl.Ir());
    }

    public List<h> gJ(int i2) {
        ArrayList arrayList = new ArrayList();
        t Cc = this.sdk.Cc();
        if (!Cc.c("persistent_postback_cache.json", n.getApplicationContext())) {
            x.H("PersistentPostbackQueueSaveTask", "Postbacks queue file does not exist.");
            return arrayList;
        }
        String a2 = Cc.a(Cc.a("persistent_postback_cache.json", n.getApplicationContext()));
        if (TextUtils.isEmpty(a2)) {
            x.H("PersistentPostbackQueueSaveTask", "Postbacks queue file has no content.");
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONObject(a2).getJSONArray("pb");
            if (x.Fn()) {
                this.logger.f("PersistentPostbackQueueSaveTask", "Deserializing " + jSONArray.length() + " postback(s)...");
            }
            arrayList.ensureCapacity(Math.max(1, jSONArray.length()));
            Integer num = (Integer) this.sdk.a(com.applovin.impl.sdk.c.b.aNE);
            for (int i3 = 0; i3 < jSONArray.length() && arrayList.size() < i2; i3++) {
                try {
                    h hVar = new h(jSONArray.getJSONObject(i3), this.sdk);
                    if (hVar.Iz() < num.intValue()) {
                        arrayList.add(hVar);
                    } else {
                        x.H("PersistentPostbackQueueSaveTask", "Skipping deserialization because maximum attempt count exceeded for postback: " + hVar);
                    }
                } catch (Throwable th) {
                    x.e("PersistentPostbackQueueSaveTask", "Unable to deserialize postback from json", th);
                    this.sdk.Cs().d("PersistentPostbackQueueSaveTask", "deserializePostback", th);
                }
            }
            if (x.Fn()) {
                this.logger.f("PersistentPostbackQueueSaveTask", "Successfully loaded postback queue with " + arrayList.size() + " postback(s).");
            }
        } catch (Throwable th2) {
            x.e("PersistentPostbackQueueSaveTask", "Failed to load postback queue", th2);
            this.sdk.Cs().d("PersistentPostbackQueueSaveTask", "deserializePostbackQueue", th2);
        }
        this.aIn = arrayList.isEmpty();
        return arrayList;
    }

    private void J(List<h> list) {
        if (!(this.aIn && list.isEmpty()) && this.aIm.compareAndSet(false, true)) {
            JSONArray jSONArray = new JSONArray();
            for (h hVar : list) {
                try {
                    jSONArray.put(hVar.IC());
                } catch (Throwable th) {
                    x.e("PersistentPostbackQueueSaveTask", "Unable to serialize postback to JSON: " + hVar, th);
                    this.sdk.Cs().d("PersistentPostbackQueueSaveTask", "serializePostback", th);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pb", jSONArray);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(jSONObject.toString().getBytes(C.UTF8_NAME));
                t Cc = this.sdk.Cc();
                Cc.a((InputStream) byteArrayInputStream, Cc.a("persistent_postback_cache.json", n.getApplicationContext()), true);
                if (x.Fn()) {
                    this.logger.f("PersistentPostbackQueueSaveTask", "Exported postback queue to disk.");
                }
            } catch (Throwable th2) {
                x.e("PersistentPostbackQueueSaveTask", "Unable to export postbacks to disk: " + jSONArray, th2);
                this.sdk.Cs().d("PersistentPostbackQueueSaveTask", "serializePostbackQueue", th2);
            }
            this.aIm.set(false);
        }
    }
}
