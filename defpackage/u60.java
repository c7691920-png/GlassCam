package defpackage;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* JADX INFO: loaded from: classes.dex */
public final class u60 extends AsyncTask {
    public final /* synthetic */ JobIntentService a;

    public u60(JobIntentService jobIntentService) {
        this.a = jobIntentService;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:18:0x0049, B:20:0x0051, B:23:0x005b), top: B:32:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005f A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        q7 q7Var;
        JobParameters jobParameters;
        while (true) {
            JobIntentService jobIntentService = this.a;
            jobIntentService.d.getClass();
            v60 v60Var = jobIntentService.d;
            synchronized (v60Var.b) {
                try {
                    JobParameters jobParameters2 = v60Var.c;
                    if (jobParameters2 != null) {
                        JobWorkItem jobWorkItemDequeueWork = jobParameters2.dequeueWork();
                        if (jobWorkItemDequeueWork != null) {
                            jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(v60Var.a.getClassLoader());
                            q7Var = new q7(9, v60Var, jobWorkItemDequeueWork, false);
                        }
                        if (q7Var != null) {
                            return null;
                        }
                        JobIntentService jobIntentService2 = this.a;
                        ((JobWorkItem) q7Var.e).getIntent();
                        jobIntentService2.a();
                        synchronized (((v60) q7Var.f).b) {
                            try {
                                jobParameters = ((v60) q7Var.f).c;
                                if (jobParameters != null) {
                                    jobParameters.completeWork((JobWorkItem) q7Var.e);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            q7Var = null;
            if (q7Var != null) {
                return null;
            }
            JobIntentService jobIntentService3 = this.a;
            ((JobWorkItem) q7Var.e).getIntent();
            jobIntentService3.a();
            synchronized (((v60) q7Var.f).b) {
                jobParameters = ((v60) q7Var.f).c;
                if (jobParameters != null) {
                    jobParameters.completeWork((JobWorkItem) q7Var.e);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.a.getClass();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.a.getClass();
    }
}
