package com.dezhong.adx.admin.util;


import com.dezhong.adx.admin.controller.bean.res.tree.TreeResponse;
import java.util.ArrayList;
import java.util.List;


/**
 * 树菜单工具类
 *
 * @author Yuxh
 * @date 2019/3/25
 */
public class TreeUtil {


    public final static List<TreeResponse> buildTreeNode(List<TreeResponse> trees) {
        List<TreeResponse> menuTrees = new ArrayList<>();
        for (TreeResponse tree : trees) {
            if (tree == null || 0 == tree.getPId()) {
                tree.setChildren(getChildrenNodes(tree.getId(), trees));
                menuTrees.add(tree);
            }
        }
        return menuTrees;
    }

    /**
     * 递归子获取子节点下的子节点
     *
     * @param pId      父ID
     * @param treeList 所有菜单集合
     * @return
     */
    private final static List<TreeResponse> getChildrenNodes(Integer pId, List<TreeResponse> treeList) {
        List<TreeResponse> newTree = new ArrayList<>();
        for (TreeResponse tree : treeList) {
            if (tree == null || 0 == pId) {
                continue;
            }
            if (tree.getPId().equals(pId) || pId.equals(tree.getPId())) {
                tree.setChildren(getChildrenNodes(tree.getId(), treeList));
                newTree.add(tree);
            }
        }
        return newTree;
    }


}
