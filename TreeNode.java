
public class TreeNode
{
    TreeNode left;
    TreeNode right;
    SolarInstallation data;
    private String instID;
    private String instIDNew;

    public TreeNode(SolarInstallation si)
    {
        data = si;
        instID = si.getInstallationID();
        left = right = null;
    }

    public boolean insert(SolarInstallation si)
    {
        instIDNew = si.getInstallationID();

        if (instIDNew.compareTo(instID) < 0)
        {
            if (left == null)
            {
                left = new TreeNode(si);
                return true;
            }
            else
                return left.insert(si);
        }
        else if (instIDNew.compareTo(instID) > 0)
        {
            if (right == null)
            {
                right = new TreeNode(si);
                return true;
            }
            else
                return right.insert(si);
        }
        else
            return false; // Duplicate Installation ID
    }
}