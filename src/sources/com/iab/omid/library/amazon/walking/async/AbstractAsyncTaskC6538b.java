package com.iab.omid.library.amazon.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.walking.async.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6538b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f13718a;

    /* renamed from: b */
    protected final b f13719b;

    /* renamed from: com.iab.omid.library.amazon.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo19198a(AbstractAsyncTaskC6538b abstractAsyncTaskC6538b);
    }

    /* renamed from: com.iab.omid.library.amazon.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo19199a();

        /* renamed from: a */
        void mo19200a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC6538b(b bVar) {
        this.f13719b = bVar;
    }

    /* renamed from: a */
    public void m19195a(a aVar) {
        this.f13718a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f13718a;
        if (aVar != null) {
            aVar.mo19198a(this);
        }
    }

    /* renamed from: a */
    public void m19197a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
