import org.antlr.v4.runtime.tree.ParseTree;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ProgramState {
    // Sentinel object for unassigned variables
    public static final Object NO_VALUE = new Object() {
        @Override
        public String toString() {
            return "no value";
        }
    };

    // Stores declared variables and their possible values
    final Map<String, Set<String>> variables = new HashMap<>();
    // Stores parsed constraints, mapped by their ID number
    final Map<Integer, Anasint.ConstraintContext> constraints = new HashMap<>();
    // Stores all parsed rules
    final Set<Anasint.RlContext> rules = new HashSet<>();

    // The current state of the program, as a set of possible state components
    private Set<Map<String, Object>> currentState = new HashSet<>();

    public ProgramState() {
        // Initialize with one empty state component
        currentState.add(new HashMap<>());
    }

    public Set<Map<String, Object>> getCurrentState() {
        return currentState;
    }

    public void setCurrentState(Set<Map<String, Object>> newState) {
        this.currentState = newState;
    }
}