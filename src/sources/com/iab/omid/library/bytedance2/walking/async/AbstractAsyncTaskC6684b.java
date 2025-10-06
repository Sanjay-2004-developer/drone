package com.iab.omid.library.bytedance2.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.walking.async.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6684b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f14151a;

    /* renamed from: b */
    protected final b f14152b;

    /* renamed from: com.iab.omid.library.bytedance2.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo19781a(AbstractAsyncTaskC6684b abstractAsyncTaskC6684b);
    }

    /* renamed from: com.iab.omid.library.bytedance2.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo19782a();

        /* renamed from: a */
        void mo19783a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC6684b(b bVar) {
        this.f14152b = bVar;
    }

    /* renamed from: a */
    public void m19778a(a aVar) {
        this.f14151a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f14151a;
        if (aVar != null) {
            aVar.mo19781a(this);
        }
    }

    /* renamed from: a */
    public void m19780a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
