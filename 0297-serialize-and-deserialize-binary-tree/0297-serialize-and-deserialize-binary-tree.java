public class Codec {
    private int idx;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        buildString(root, sb);
        return sb.toString();
    }

    private void buildString(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append('#');
            return;
        }
        // Only append comma after numbers; '#' is single-char and needs no delimiter
        sb.append(node.val).append(',');
        buildString(node.left, sb);
        buildString(node.right, sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        idx = 0;
        return buildTree(data.toCharArray());
    }

    private TreeNode buildTree(char[] chars) {
        if (chars[idx] == '#') {
            idx++; // Advance past '#'
            return null;
        }

        // Fast manual integer parsing (handles negative signs and multi-digit ints)
        boolean isNegative = false;
        if (chars[idx] == '-') {
            isNegative = true;
            idx++;
        }

        int val = 0;
        while (chars[idx] != ',') {
            val = val * 10 + (chars[idx++] - '0');
        }
        idx++; // Advance past ','

        TreeNode node = new TreeNode(isNegative ? -val : val);
        node.left = buildTree(chars);
        node.right = buildTree(chars);
        return node;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna