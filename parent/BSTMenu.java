package parent;

import child.Menu;

public class BSTMenu {
    private NodeBSTMenu root;

    public int insert(Menu data) {
        if (search(data.getKode()) != null) {
            return 0;
        }

        NodeBSTMenu nn = new NodeBSTMenu(data);
        NodeBSTMenu current = root;
        NodeBSTMenu induk = null;

        while (current != null) {
            induk = current;
            if (data.getKode().compareTo(current.data.getKode()) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        if (induk == null) {
            root = nn;
        } else if (data.getKode().compareTo(induk.data.getKode()) < 0) {
            induk.left = nn;
        } else {
            induk.right = nn;
        }
        return 1;
    }

    public Menu search(String Kode) {
        NodeBSTMenu current = root;

        while (current != null && !current.data.getKode().equals(Kode)) {
            if (Kode.compareTo(current.data.getKode()) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        if (current == null) {
            return null;
        }
        return current.data;
    }

    public int delete(String Kode) {
        if (search(Kode) == null) {
            return 0;
        }
        root = deleteNode(root, Kode);
        return 1;
    }

    private NodeBSTMenu deleteNode(NodeBSTMenu node, String kode) {
        int hasil = kode.compareTo(node.data.getKode());

        if (hasil < 0) {
            node.left = deleteNode(node.left, kode);
        } else if (hasil > 0) {
            node.right = deleteNode(node.right, kode);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            NodeBSTMenu pengganti = node.right;
            while (pengganti.left != null) {
                pengganti = pengganti.left;
            }
            node.data = pengganti.data;
            node.right = deleteNode(node.right, pengganti.data.getKode());
        }
        return node;
    }

    public void inOrder() {
        inOrder(root);
    }

    private void inOrder(NodeBSTMenu node) {
        if (node != null) {
            inOrder(node.left);
            System.out.println(node.data.toString());
            inOrder(node.right);
        }
    }

    public void preOrder() {
        preOrder(root);
    }

    private void preOrder(NodeBSTMenu node) {
        if (node != null) {
            System.out.println(node.data.toString());
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    public void postOrder() {
        postOrder(root);
    }

    private void postOrder(NodeBSTMenu node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.println(node.data.toString());
        }
    }

    public Menu findMin() {
        if (root == null) {
            return null;
        }
        NodeBSTMenu current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public Menu findMax() {
        if (root == null) {
            return null;
        }
        NodeBSTMenu current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public int height() {
        return height(root);
    }

    private int height(NodeBSTMenu node) {
        if (node == null) {
            return -1;
        }
        int kiri = height(node.left);
        int kanan = height(node.right);

        if (kiri > kanan) {
            return kiri + 1;
        }
        return kanan + 1;
    }

    public int countNodes() {
        return countNodes(root);
    }

    private int countNodes(NodeBSTMenu node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }
}
