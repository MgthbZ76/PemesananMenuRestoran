package parent;

import child.Menu;

class NodeBSTMenu {
    public Menu data;
    public NodeBSTMenu left;
    public NodeBSTMenu right;

    public NodeBSTMenu(Menu data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}