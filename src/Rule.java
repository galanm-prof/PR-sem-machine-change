import org.antlr.v4.runtime.tree.ParseTree;

public class Rule {
    final ParseTree condition;
    final ParseTree actions;

    public Rule(ParseTree condition, ParseTree actions) {
        this.condition = condition;
        this.actions = actions;
    }
}
