<template>
  <div>
    <el-tree :data="menus"
             show-checkbox
             :props="defaultProps"
             node-key="catId"
             :default-expanded-keys="expandKey"
             :expand-on-click-node="false"
             :draggable="true"
             :allow-drop="allowDrop"
             @node-drop="handleDrop"
    >
     <span class="custom-tree-node" slot-scope="{ node, data }">
        <span>{{ node.label }}</span>
        <span>
          <el-button
            type="text"
            size="mini"
            v-if="node.level <= 2"
            @click="() => append(data)">
            Append
          </el-button>
          <el-button
            type="text"
            size="mini"
            v-if="node.childNodes.length ===0 "
            @click="() => remove(node, data)">
            Delete
          </el-button>
          <el-button
            type="text"
            size="mini"
            @click="() => edit(data)">
            Edit
          </el-button>
        </span>
      </span>
    </el-tree>

    <el-dialog
      :title=title
      :visible.sync="dialogVisible"
      :close-on-click-modal="false"
      width="30%"
    >
      <el-form :model="category">
        <el-form-item label="分类名称">
          <el-input v-model="category.name" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="图标">
          <el-input v-model="category.icon" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="计量单位">
          <el-input v-model="category.productUnit" autocomplete="off"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
    <el-button @click="dialogVisible = false">取 消</el-button>
    <el-button type="primary" @click="addCategory">确 定</el-button>
  </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  data() {
    return {
      updateNodes: [],
      maxLevel: 0,
      title: "",
      category: {
        catId: null,
        name: "",
        parentCid: 0,
        catLevel: 0,
        showStatus: 1,
        sort: 0,
        icon: "",
        productUnit: "",
        productCount: 0
      },
      dialogVisible: false,
      expandKey: [],
      menus: [],
      defaultProps: {
        children: 'children',
        label: 'name'
      }
    }
  },
  methods: {

    /**
     * 1.处理托拽后的父亲节点
     * 2.处理托拽后的排序问题
     * 3.处理子节点的层级关系
     * @param draggingNode
     * @param dropNode
     * @param dropType
     * @param ev
     */
    handleDrop(draggingNode, dropNode, dropType, ev) {
      // 清空之前的记录
      this.updateNodes = []

      let pCid = 0;
      let siblings = null;

      if (dropType === "before" || dropType === "after") {
        // ✅ 安全获取父ID（解决根节点报错）
        pCid = dropNode.parent?.data?.catId || 0;
        siblings = dropNode.parent.childNodes;
      } else {
        pCid = dropNode.data.catId;
        siblings = dropNode.childNodes;
      }

      // ✅ 防止 undefined.length 报错
      if (!siblings) return;

      for (let i = 0; i < siblings.length; i++) {
        if (siblings[i].data.catId === draggingNode.data.catId) {
          let catLevel = draggingNode.level;

          // 跨层级了，递归更新子节点层级
          if (siblings[i].level !== draggingNode.level) {
            catLevel = siblings[i].level;
            this.updateChildNodeLevel(siblings[i]); // ✅ 传当前节点，正确
          }

          this.updateNodes.push({
            catId: siblings[i].data.catId,
            sort: i,
            parentCid: pCid,
            catLevel: catLevel
          });
        } else {
          this.updateNodes.push({
            catId: siblings[i].data.catId,
            sort: i
          });
        }
      }
      this.$http({
        url: this.$http.adornUrl("/product/category/update/sort"),
        method: "post",
        data: this.$http.adornData(this.updateNodes, false)
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.$message({
            message: "菜单保存成功",
            type: "success"
          })
          this.getMenus();
          this.expandKey = [pCid];
        } else {
          this.$message({
            message: "菜单保存失败",
          })
        }
      })
    },
    updateChildNodeLevel(node) {
      // 必须判断 childNodes 是否存在
      if (!node.childNodes || node.childNodes.length === 0) {
        return;
      }

      for (let i = 0; i < node.childNodes.length; i++) {
        let child = node.childNodes[i];

        // ✅ 子节点的层级 = 父节点层级 + 1（正确逻辑）
        this.updateNodes.push({
          catId: child.data.catId,
          catLevel: node.level + 1  // ✅ 这里修复了！
        });

        // 递归
        this.updateChildNodeLevel(child);
      }
    },

    /**
     * 判断是否能托拽到指定位置
     */
    allowDrop(draggingNode, dropNode, type) {
      // 最终会变成几级
      let newLevel = 0
      if (type === "inner") {
        // 拖进去 → 新层级 = 目标节点层级 + 1
        newLevel = dropNode.level + 1
      } else {
        // 拖前后 → 新层级 = 目标节点父层级 + 1
        newLevel = dropNode.parent.level + 1
      }
      // 只要 ≤3 就允许拖
      return newLevel <= 3
    },
    countLevel(node) {
      if (node.children != null && node.children.length > 0) {
        for (let i = 0; i < node.children.length; i++) {
          if (node.children[i].catLevel > this.maxLevel) {
            this.maxLevel = node.children[i].catLevel
          }
          this.countLevel(node.children[i])
        }
      }

    },
    edit(data) {
      this.title = "编辑菜单"
      this.dialogVisible = true;
      this.$http({
        url: this.$http.adornUrl(`/product/category/info/${data.catId}`),
        method: 'get',
      }).then(({data}) => {
        console.log("data", data)
        this.category.name = data.category.name;
        this.category.catId = data.category.catId
        this.category.icon = data.category.icon;
        this.category.productUnit = data.category.productUnit;
        this.category.parentCid = data.category.parentCid;
      })

    },
    reset() {
      this.category = {
        catId: null,
        name: "",
        parentCid: 0,
        catLevel: 0,
        showStatus: 1,
        sort: 0,
        icon: "",
        productUnit: "",
        productCount: 0
      }
    },
    append(data) {
      this.reset();
      this.title = "添加菜单"
      this.dialogVisible = true;
      this.category.parentCid = data.catId
      this.category.catLevel = data.catLevel + 1
      console.log("category" + this.category)
    },
    addCategory() {
      if (this.category.catId) {
        var {catId, name, icon, productUnit} = this.category
        var data = {catId, name, icon, productUnit}
        //有id为修改，没有为添加
        this.$http({
          url: this.$http.adornUrl('/product/category/update'),
          method: 'post',
          data: this.$http.adornData(data, false)
        }).then(({data}) => {
          this.$message({
            type: 'success',
            message: '分类修改成功!'
          });
          this.dialogVisible = false;
          this.getMenus()
          this.expandKey = [this.category.parentCid]
        })

      } else {
        this.$http({
          url: this.$http.adornUrl('/product/category/save'),
          method: 'post',
          data: this.$http.adornData(this.category, false)
        }).then(({data}) => {
          this.$message({
            type: 'success',
            message: '分类保存成功!'
          });
          this.dialogVisible = false;
          this.getMenus()
          this.expandKey = [this.category.parentCid]
        })
      }
    },
    remove(node, data) {
      var ids = [data.catId]
      this.$confirm(`是否删除${data.name}菜单, 是否继续?`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http({
          url: this.$http.adornUrl('/product/category/delete'),
          method: 'post',
          data: this.$http.adornData(ids, false)
        }).then(({data}) => {
          this.$message({
            type: 'success',
            message: '删除成功!'
          });
          this.getMenus()

          this.expandKey = [node.parent.data.catId]

        })
      })
        .catch(() => {
          this.$message({
            type: 'info',
            message: '已取消删除'
          });
        })
    },


    getMenus() {
      this.$http({
        url: this.$http.adornUrl('/product/category/list/tree'),
        method: 'get'
      }).then(({data}) => {
        this.menus = data.data
      })
    },
  },
  created() {
    this.getMenus()
  }
}
</script>

<style scoped lang="scss">
</style>
