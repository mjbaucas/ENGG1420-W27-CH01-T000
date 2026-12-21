import java.nio.file.*;
import java.io.IOException;
public class ChallengeTests {
    interface Task { void run() throws Exception; }
    interface PathTask { void run(Path path) throws Exception; }
    static int passed=0, failed=0;
    static void check(boolean ok) { if(!ok) throw new AssertionError("check failed"); }
    static void expect(Class<? extends Throwable> type, Task task) throws Exception {
        try { task.run(); } catch(Throwable t) {
            if(type.isInstance(t)) return;
            throw new AssertionError("Expected "+type.getSimpleName()+", got "+t);
        }
        throw new AssertionError("Expected "+type.getSimpleName());
    }
    static void withFile(String content, PathTask task) throws Exception {
        Path p=Files.createTempFile("engg1420","txt");
        try { Files.writeString(p,content); task.run(p); }
        finally { Files.deleteIfExists(p); }
    }
    static void run(String name,Task t) {
        try {t.run(); passed++; System.out.println("PASS "+name);}
        catch(Throwable e) {failed++; System.out.println("FAIL "+name+": "+e);}
    }
    public static void main(String[] args) {
        run("initial capacity", () -> { check(new LabSession(10).remaining()==10); });
        run("successful reservation", () -> { LabSession s=new LabSession(10); check(s.reserve(4)); check(s.remaining()==6); });
        run("exact capacity", () -> { LabSession s=new LabSession(3); check(s.reserve(3)); check(s.remaining()==0); });
        run("invalid request no change", () -> { LabSession s=new LabSession(5); check(!s.reserve(0)); check(!s.reserve(6)); check(s.remaining()==5); });
        run("invalid constructor", () -> { expect(IllegalArgumentException.class, () -> new LabSession(0)); });
        System.out.println(passed+" passed, "+failed+" failed");
        if(failed>0) System.exit(1);
    }
}
