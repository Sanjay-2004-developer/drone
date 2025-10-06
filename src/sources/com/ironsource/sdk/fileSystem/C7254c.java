package com.ironsource.sdk.fileSystem;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.network.C7167b;
import com.ironsource.sdk.data.C7247e;
import com.ironsource.sdk.fileSystem.C7252a;
import com.ironsource.sdk.precache.C7271a;
import com.ironsource.sdk.precache.C7275e;
import com.ironsource.sdk.precache.InterfaceC7277g;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.services.C7300a;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.fileSystem.c */
/* loaded from: classes3.dex */
public class C7254c {

    /* renamed from: a */
    private final Context f18385a;

    /* renamed from: b */
    private final C7275e f18386b;

    /* renamed from: c */
    private final HandlerC7253b f18387c;

    /* renamed from: d */
    private final C7257f f18388d;

    /* renamed from: com.ironsource.sdk.fileSystem.c$a */
    class a implements InterfaceC7277g {

        /* renamed from: a */
        final /* synthetic */ InterfaceC7277g f18389a;

        /* renamed from: com.ironsource.sdk.fileSystem.c$a$a, reason: collision with other inner class name */
        class C9456a extends JSONObject {
            C9456a() throws JSONException {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        a(InterfaceC7277g interfaceC7277g) {
            this.f18389a = interfaceC7277g;
        }

        @Override // com.ironsource.sdk.precache.InterfaceC7277g
        /* renamed from: a */
        public void mo23250a(C7255d c7255d) {
            this.f18389a.mo23250a(c7255d);
            try {
                C7254c.this.f18388d.m23568a(c7255d.getName(), new C9456a());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.ironsource.sdk.precache.InterfaceC7277g
        /* renamed from: a */
        public void mo23251a(C7255d c7255d, C7247e c7247e) {
            this.f18389a.mo23251a(c7255d, c7247e);
        }
    }

    public C7254c(Context context, C7275e c7275e, HandlerC7253b handlerC7253b, C7257f c7257f) {
        this.f18385a = context;
        this.f18386b = c7275e;
        this.f18387c = handlerC7253b;
        this.f18388d = c7257f;
    }

    /* renamed from: a */
    public void m23557a(C7255d c7255d) throws Exception {
        if (c7255d.exists()) {
            if (!c7255d.delete()) {
                throw new Exception("Failed to delete file");
            }
            this.f18388d.m23567a(c7255d.getName());
        }
    }

    /* renamed from: a */
    public void m23558a(C7255d c7255d, String str, int i2, int i3, InterfaceC7277g interfaceC7277g) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception(C7252a.a.f18359a);
        }
        if (C7300a.m23908d(this.f18386b.m23721a()) <= 0) {
            throw new Exception(C7271a.f18491A);
        }
        if (!SDKUtils.isExternalStorageAvailable()) {
            throw new Exception(C7271a.f18492B);
        }
        if (!C7167b.m22847g(this.f18385a)) {
            throw new Exception(C7271a.f18493C);
        }
        this.f18387c.m23555a(c7255d.getPath(), new a(interfaceC7277g));
        if (!c7255d.exists()) {
            this.f18386b.m23725b(c7255d, str, i2, i3, this.f18387c);
            return;
        }
        Message message = new Message();
        message.obj = c7255d;
        message.what = 1015;
        this.f18387c.sendMessage(message);
    }

    /* renamed from: a */
    public void m23559a(C7255d c7255d, JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            throw new Exception("Missing attributes to update");
        }
        if (!c7255d.exists()) {
            throw new Exception("File does not exist");
        }
        if (!this.f18388d.m23571b(c7255d.getName(), jSONObject)) {
            throw new Exception("Failed to update attribute");
        }
    }

    /* renamed from: b */
    public void m23560b(C7255d c7255d) throws Exception {
        if (c7255d.exists()) {
            ArrayList<C7255d> filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(c7255d);
            if (!(IronSourceStorageUtils.deleteFolderContentRecursive(c7255d) && c7255d.delete())) {
                throw new Exception("Failed to delete folder");
            }
            this.f18388d.m23569a(filesInFolderRecursive);
        }
    }

    /* renamed from: c */
    public JSONObject m23561c(C7255d c7255d) throws Exception {
        if (c7255d.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(c7255d, this.f18388d.m23570b());
        }
        throw new Exception("Folder does not exist");
    }

    /* renamed from: d */
    public long m23562d(C7255d c7255d) throws Exception {
        if (c7255d.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(c7255d);
        }
        throw new Exception("Folder does not exist");
    }
}
