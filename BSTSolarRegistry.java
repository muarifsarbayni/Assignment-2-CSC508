
public class BSTSolarRegistry
{
    private TreeNode root;

    public BSTSolarRegistry()
    {
        root = null;
    }

    //insert (no duplicate IDs)
    public boolean insertInstallation(SolarInstallation si)
    {
        if (root == null)
        {
            root = new TreeNode(si);
            return true;
        }
        else
            return root.insert(si);
    }

    //searching
    //non-recursive method
    public void searchInstallation(String installationID)
    {
        if (root == null)
            System.out.println("No installations exist in the registry.");
        else
        {
            StringBuilder path = new StringBuilder();
            SolarInstallation found = searchRec(root, installationID, path);
            System.out.println("Visited path: " + path.toString());
            if (found != null)
                System.out.println("Installation found: " + found.toString());
            else
                System.out.println("Installation with ID '" + installationID + "' does not exist.");
        }
    }

    //recursive method
    private SolarInstallation searchRec(TreeNode node, String targetID, StringBuilder path)
    {
        if (node == null)
            return null;

        if (path.length() > 0)
            path.append(" -> ");
        path.append(node.data.getInstallationID());

        if (targetID.compareTo(node.data.getInstallationID()) == 0)
            return node.data;
        else if (targetID.compareTo(node.data.getInstallationID()) < 0)
            return searchRec(node.left, targetID, path);
        else
            return searchRec(node.right, targetID, path);
    }

    //display all
    //non-recursive method
    public void displayAllInOrder()
    {
        if (root == null)
            System.out.println("No installations exist in the registry.");
        else
        {
            System.out.println("--- All Solar Installations (In-Order Traversal) ---");
            displayInOrderRec(root);
        }
    }

    //recursive method
    private void displayInOrderRec(TreeNode node)
    {
        if (node == null)
            return;
        displayInOrderRec(node.left);
        System.out.println(node.data.toString());
        displayInOrderRec(node.right);
    }

    //count total records
    //non-recursive method
    public int countTotalInstallations()
    {
        return countNodesRec(root);
    }

    //recursive method
    private int countNodesRec(TreeNode node)
    {
        if (node == null)
            return 0;
        return 1 + countNodesRec(node.left) + countNodesRec(node.right);
    }

    //retrieve within range
    //non-recursive method
    public void displayRange(String minID, String maxID)
    {
        if (root == null)
            System.out.println("No installations exist in the registry.");
        else if (minID.compareTo(maxID) > 0)
            System.out.println("Invalid range: minimum ID cannot be greater than maximum ID.");
        else
        {
            System.out.println("--- Installations in Range [" + minID + " .. " + maxID + "] ---");
            int matches = displayRangeRec(root, minID, maxID);
            if (matches == 0)
                System.out.println("No matching installations found in this range.");
        }
    }

    //recursive method
    private int displayRangeRec(TreeNode node, String minID, String maxID)
    {
        if (node == null)
            return 0;

        int count = 0;
        String currentID = node.data.getInstallationID();

        if (currentID.compareTo(minID) > 0)
            count += displayRangeRec(node.left, minID, maxID);

        if (currentID.compareTo(minID) >= 0 && currentID.compareTo(maxID) <= 0)
        {
            System.out.println(node.data.toString());
            count++;
        }

        if (currentID.compareTo(maxID) < 0)
            count += displayRangeRec(node.right, minID, maxID);

        return count;
    }

    //get tree height
    //non-recursive method
    public int getTreeHeight()
    {
        return heightRec(root);
    }

    //recursive method
    private int heightRec(TreeNode node)
    {
        if (node == null)
            return -1;
        int leftH = heightRec(node.left);
        int rightH = heightRec(node.right);
        if (leftH > rightH)
            return 1 + leftH;
        else
            return 1 + rightH;
    }

    //count leaf nodes
    //non-recursive method
    public int countLeafNodes()
    {
        return countLeavesRec(root);
    }

    //recursive method
    private int countLeavesRec(TreeNode node)
    {
        if (node == null)
            return 0;
        if (node.left == null && node.right == null)
            return 1;
        return countLeavesRec(node.left) + countLeavesRec(node.right);
    }

    //count above treshold
    //non-recursive method
    public int countAboveThreshold(String thresholdID)
    {
        return countAboveThresholdRec(root, thresholdID);
    }

    //recursive method
    private int countAboveThresholdRec(TreeNode node, String thresholdID)
    {
        if (node == null)
            return 0;
        int count = 0;
        if (node.data.getInstallationID().compareTo(thresholdID) > 0)
            count++;
        count += countAboveThresholdRec(node.left, thresholdID);
        count += countAboveThresholdRec(node.right, thresholdID);
        return count;
    }
}