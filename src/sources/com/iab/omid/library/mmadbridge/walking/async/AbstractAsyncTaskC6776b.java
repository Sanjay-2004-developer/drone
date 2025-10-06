package com.iab.omid.library.mmadbridge.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.walking.async.b */
/* loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6776b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f14401a;

    /* renamed from: b */
    protected final b f14402b;

    /* renamed from: com.iab.omid.library.mmadbridge.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo20251a(AbstractAsyncTaskC6776b abstractAsyncTaskC6776b);
    }

    /* renamed from: com.iab.omid.library.mmadbridge.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo20252a();

        /* renamed from: a */
        void mo20253a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC6776b(b bVar) {
        this.f14402b = bVar;
    }

    /* renamed from: a */
    public void m20248a(a aVar) {
        this.f14401a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f14401a;
        if (aVar != null) {
            aVar.mo20251a(this);
        }
    }

    /* renamed from: a */
    public void m20250a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
