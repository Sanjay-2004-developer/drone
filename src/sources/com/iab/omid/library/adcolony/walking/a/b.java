package com.iab.omid.library.adcolony.walking.a;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class b extends AsyncTask<Object, Void, String> {

    /* renamed from: a, reason: collision with root package name */
    private a f7900a;

    /* renamed from: d, reason: collision with root package name */
    protected final InterfaceC0188b f7901d;

    public interface a {
        void a(b bVar);
    }

    /* renamed from: com.iab.omid.library.adcolony.walking.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0188b {
        void a(JSONObject jSONObject);

        JSONObject b();
    }

    public b(InterfaceC0188b interfaceC0188b) {
        this.f7901d = interfaceC0188b;
    }

    public void a(a aVar) {
        this.f7900a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f7900a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
