package com.iab.omid.library.applovin.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.async.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6584b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f13846a;

    /* renamed from: b */
    protected final b f13847b;

    /* renamed from: com.iab.omid.library.applovin.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo19432a(AbstractAsyncTaskC6584b abstractAsyncTaskC6584b);
    }

    /* renamed from: com.iab.omid.library.applovin.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo19433a();

        /* renamed from: a */
        void mo19434a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC6584b(b bVar) {
        this.f13847b = bVar;
    }

    /* renamed from: a */
    public void m19429a(a aVar) {
        this.f13846a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f13846a;
        if (aVar != null) {
            aVar.mo19432a(this);
        }
    }

    /* renamed from: a */
    public void m19431a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
