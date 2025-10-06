package com.iab.omid.library.mmadbridge.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.internal.C6750c;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.walking.async.f */
/* loaded from: classes3.dex */
public class AsyncTaskC6780f extends AbstractAsyncTaskC6775a {
    public AsyncTaskC6780f(AbstractAsyncTaskC6776b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m20259b(String str) {
        C6750c m20079c = C6750c.m20079c();
        if (m20079c != null) {
            for (C6740a c6740a : m20079c.m20082b()) {
                if (this.f14398c.contains(c6740a.getAdSessionId())) {
                    c6740a.getAdSessionStatePublisher().m20149b(str, this.f14400e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C6765c.m20185h(this.f14399d, this.f14402b.mo20252a())) {
            return null;
        }
        this.f14402b.mo20253a(this.f14399d);
        return this.f14399d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC6776b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m20259b(str);
        }
        super.onPostExecute(str);
    }
}
