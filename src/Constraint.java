import org.antlr.v4.runtime.tree.ParseTree;

public class Constraint {
    final int id;
    final ParseTree premise;
    final ParseTree conclusion;

    public Constraint(int id, ParseTree premise, ParseTree conclusion) {
        this.id = id;
        this.premise = premise;
        this.conclusion = conclusion;
    }
}
