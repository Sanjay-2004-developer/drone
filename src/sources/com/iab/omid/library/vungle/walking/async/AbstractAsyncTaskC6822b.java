package com.iab.omid.library.vungle.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.async.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6822b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f14529a;

    /* renamed from: b */
    protected final b f14530b;

    /* renamed from: com.iab.omid.library.vungle.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo20486a(AbstractAsyncTaskC6822b abstractAsyncTaskC6822b);
    }

    /* renamed from: com.iab.omid.library.vungle.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo20487a();

        /* renamed from: a */
        void mo20488a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC6822b(b bVar) {
        this.f14530b = bVar;
    }

    /* renamed from: a */
    public void m20483a(a aVar) {
        this.f14529a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f14529a;
        if (aVar != null) {
            aVar.mo20486a(this);
        }
    }

    /* renamed from: a */
    public void m20485a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
