package com.iab.omid.library.bigosg.h.a;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class b extends AsyncTask<Object, Void, String> {

    /* renamed from: d, reason: collision with root package name */
    a f8323d;

    /* renamed from: e, reason: collision with root package name */
    protected final InterfaceC0198b f8324e;

    public interface a {
        void a();
    }

    /* renamed from: com.iab.omid.library.bigosg.h.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0198b {
        JSONObject a();

        void a(JSONObject jSONObject);
    }

    public b(InterfaceC0198b interfaceC0198b) {
        this.f8324e = interfaceC0198b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f8323d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
