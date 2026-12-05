package test;

public abstract class SelfStoppingThread extends Thread
{
    @Override
    public final void run()
    {
        try
        {
            doRun();
        }
        catch (final Stop stop)
        {
            //optional logging
        }
    }

    abstract void doRun();

    protected final void stopSelf()
    {
        throw new Stop();
    }

    private static final class Stop extends RuntimeException {};
}
