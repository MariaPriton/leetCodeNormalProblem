import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;

public class JavaVersionBasedFeatures {
    public static void main(String[] args) throws Exception {
        scriptType();
    }

    public static void scriptType() throws Exception {
        ScriptEngineManager mgr = new ScriptEngineManager();
        ScriptEngine engine = mgr.getEngineByName("JavaScript");
        if (engine == null) {
            System.err.println("JavaScript engine not found. Add dependencies.");
            return;
        }
        engine.put("name", "World");
        engine.eval("print('Hello ' + name);");

    }
}
