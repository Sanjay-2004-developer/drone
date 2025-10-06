package com.ironsource.mediationsdk.bidding;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.environment.workerthread.WorkerManager;
import com.ironsource.environment.workerthread.WorkerResult;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.ironsource.mediationsdk.bidding.d */
/* loaded from: classes3.dex */
public class C6991d {

    /* renamed from: com.ironsource.mediationsdk.bidding.d$a */
    class a implements WorkerManager.WorkEndedListener<C6992e> {

        /* renamed from: a */
        final /* synthetic */ b f15365a;

        a(b bVar) {
            this.f15365a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkCompleted(List<WorkerResult<C6992e>> list, long j2) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (WorkerResult<C6992e> workerResult : list) {
                if (workerResult instanceof WorkerResult.Completed) {
                    arrayList2.add((C6992e) ((WorkerResult.Completed) workerResult).data);
                } else if (workerResult instanceof WorkerResult.Canceled) {
                    arrayList.add(((CallableC6988a) ((WorkerResult.Canceled) workerResult).callable).m21180c());
                } else if (workerResult instanceof WorkerResult.Failed) {
                    WorkerResult.Failed failed = (WorkerResult.Failed) workerResult;
                    CallableC6988a callableC6988a = (CallableC6988a) failed.callable;
                    arrayList2.add(new C6992e(callableC6988a.m21181d(), callableC6988a.m21180c(), null, 0L, failed.exception.getMessage()));
                }
            }
            C6991d.this.m21185a(arrayList2, arrayList, j2);
            this.f15365a.mo21009a(arrayList2, j2, arrayList);
        }

        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkFailed(String str) {
            String str2 = "failed to collect bidding data, error= " + str;
            IronLog.INTERNAL.verbose(str2);
            this.f15365a.onFailure(str2);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.bidding.d$b */
    public interface b {
        /* renamed from: a */
        void mo21009a(List<C6992e> list, long j2, List<String> list2);

        void onFailure(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21185a(List<C6992e> list, List<String> list2, long j2) {
        IronLog ironLog;
        StringBuilder sb;
        String m21188b;
        IronLog.INTERNAL.verbose("tokens received=" + list.size() + ", reached timeout=" + list2.size() + ", total duration=" + j2 + " millis");
        for (C6992e c6992e : list) {
            if (c6992e.m21187a() != null) {
                ironLog = IronLog.INTERNAL;
                sb = new StringBuilder();
                sb.append(c6992e.m21189c());
                sb.append(" - success (");
                sb.append(c6992e.m21191e());
                m21188b = " millis)";
            } else {
                ironLog = IronLog.INTERNAL;
                sb = new StringBuilder();
                sb.append(c6992e.m21189c());
                sb.append(" - failed (");
                sb.append(c6992e.m21191e());
                sb.append(" millis) error: ");
                m21188b = c6992e.m21188b();
            }
            sb.append(m21188b);
            ironLog.verbose(sb.toString());
        }
        for (String str : list2) {
            IronLog.INTERNAL.verbose(str + " reached timeout");
        }
    }

    /* renamed from: a */
    public void m21186a(List<CallableC6988a> list, b bVar, long j2, TimeUnit timeUnit) {
        try {
            if (list.isEmpty()) {
                IronLog.INTERNAL.verbose("BiddingDataCallable list is empty");
                return;
            }
            WorkerManager workerManager = new WorkerManager(IronSourceThreadManager.INSTANCE.getThreadPoolExecutor());
            Iterator<CallableC6988a> it = list.iterator();
            while (it.hasNext()) {
                workerManager.addCallable(it.next());
            }
            IronLog.INTERNAL.verbose("instances=" + list.size() + ", timeout=" + j2 + " millis");
            workerManager.startWork(new a(bVar), j2, timeUnit);
        } catch (Throwable th) {
            String str = "Exception - failed to collect bidding data, error= " + th.getMessage();
            IronLog.INTERNAL.error(str);
            bVar.onFailure(str);
        }
    }
}
