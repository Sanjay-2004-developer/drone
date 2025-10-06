package com.ironsource.sdk.fileSystem;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.fileSystem.a;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11809a;

    /* renamed from: b, reason: collision with root package name */
    private final com.ironsource.sdk.precache.e f11810b;

    /* renamed from: c, reason: collision with root package name */
    private final b f11811c;

    /* renamed from: d, reason: collision with root package name */
    private final f f11812d;

    class a implements com.ironsource.sdk.precache.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.precache.g f11813a;

        /* renamed from: com.ironsource.sdk.fileSystem.c$a$a, reason: collision with other inner class name */
        class C0246a extends JSONObject {
            C0246a() throws JSONException {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        a(com.ironsource.sdk.precache.g gVar) {
            this.f11813a = gVar;
        }

        @Override // com.ironsource.sdk.precache.g
        public void a(d dVar) {
            this.f11813a.a(dVar);
            try {
                c.this.f11812d.a(dVar.getName(), new C0246a());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.ironsource.sdk.precache.g
        public void a(d dVar, com.ironsource.sdk.data.e eVar) {
            this.f11813a.a(dVar, eVar);
        }
    }

    public c(Context context, com.ironsource.sdk.precache.e eVar, b bVar, f fVar) {
        this.f11809a = context;
        this.f11810b = eVar;
        this.f11811c = bVar;
        this.f11812d = fVar;
    }

    public void a(d dVar) throws Exception {
        if (dVar.exists()) {
            if (!dVar.delete()) {
                throw new Exception("Failed to delete file");
            }
            this.f11812d.a(dVar.getName());
        }
    }

    public void a(d dVar, String str, int i2, int i3, com.ironsource.sdk.precache.g gVar) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception(a.C0245a.f11783a);
        }
        if (com.ironsource.services.a.d(this.f11810b.a()) <= 0) {
            throw new Exception(com.ironsource.sdk.precache.a.A);
        }
        if (!SDKUtils.isExternalStorageAvailable()) {
            throw new Exception(com.ironsource.sdk.precache.a.B);
        }
        if (!com.ironsource.network.b.g(this.f11809a)) {
            throw new Exception(com.ironsource.sdk.precache.a.C);
        }
        this.f11811c.a(dVar.getPath(), new a(gVar));
        if (!dVar.exists()) {
            this.f11810b.b(dVar, str, i2, i3, this.f11811c);
            return;
        }
        Message message = new Message();
        message.obj = dVar;
        message.what = 1015;
        this.f11811c.sendMessage(message);
    }

    public void a(d dVar, JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            throw new Exception("Missing attributes to update");
        }
        if (!dVar.exists()) {
            throw new Exception("File does not exist");
        }
        if (!this.f11812d.b(dVar.getName(), jSONObject)) {
            throw new Exception("Failed to update attribute");
        }
    }

    public void b(d dVar) throws Exception {
        if (dVar.exists()) {
            ArrayList<d> filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(dVar);
            if (!(IronSourceStorageUtils.deleteFolderContentRecursive(dVar) && dVar.delete())) {
                throw new Exception("Failed to delete folder");
            }
            this.f11812d.a(filesInFolderRecursive);
        }
    }

    public JSONObject c(d dVar) throws Exception {
        if (dVar.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(dVar, this.f11812d.b());
        }
        throw new Exception("Folder does not exist");
    }

    public long d(d dVar) throws Exception {
        if (dVar.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(dVar);
        }
        throw new Exception("Folder does not exist");
    }
}
