package com.iab.omid.library.ironsrc.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.internal.C6704c;
import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.walking.async.f */
/* loaded from: classes3.dex */
public class AsyncTaskC6734f extends AbstractAsyncTaskC6729a {
    public AsyncTaskC6734f(AbstractAsyncTaskC6730b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m20024b(String str) {
        C6704c m19844c = C6704c.m19844c();
        if (m19844c != null) {
            for (C6694a c6694a : m19844c.m19847b()) {
                if (this.f14273c.contains(c6694a.getAdSessionId())) {
                    c6694a.getAdSessionStatePublisher().m19914b(str, this.f14275e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C6719c.m19950h(this.f14274d, this.f14277b.mo20017a())) {
            return null;
        }
        this.f14277b.mo20018a(this.f14274d);
        return this.f14274d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC6730b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m20024b(str);
        }
        super.onPostExecute(str);
    }
}
