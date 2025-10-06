package com.iab.omid.library.amazon.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class b extends AsyncTask<Object, Void, String> {

    /* renamed from: a, reason: collision with root package name */
    private a f8026a;

    /* renamed from: b, reason: collision with root package name */
    protected final InterfaceC0191b f8027b;

    public interface a {
        void a(b bVar);
    }

    /* renamed from: com.iab.omid.library.amazon.walking.async.b$b, reason: collision with other inner class name */
    public interface InterfaceC0191b {
        JSONObject a();

        void a(JSONObject jSONObject);
    }

    public b(InterfaceC0191b interfaceC0191b) {
        this.f8027b = interfaceC0191b;
    }

    public void a(a aVar) {
        this.f8026a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f8026a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
