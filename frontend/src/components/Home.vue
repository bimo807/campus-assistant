<template>
  <div class="home-container">
    <el-container class="container">
      <el-header class="header">
        <div class="header-left">
          <el-button type="text" class="menu-toggle" @click="toggleSidebar">
            <el-icon><i-ep-menu /></el-icon>
          </el-button>
          <div class="logo">
            <el-icon class="logo-icon"><i-ep-school /></el-icon>
            <span class="logo-text">校园业务服务系统</span>
          </div>
        </div>
        <div class="header-right">
          <el-dropdown trigger="click">
            <div class="user-dropdown">
              <el-avatar :size="32" :src="userAvatar"></el-avatar>
              <span class="user-name">{{ user?.username }}</span>
              <el-icon class="arrow-icon"><i-ep-arrow-down /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item><el-icon><i-ep-user /></el-icon> 个人中心</el-dropdown-item>
                <el-dropdown-item><el-icon><i-ep-setting /></el-icon> 系统设置</el-dropdown-item>
                <el-dropdown-item divided @click="logout"><el-icon><i-ep-switch-button /></el-icon> 退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-container class="main-container">
        <el-aside :width="sidebarCollapsed ? '64px' : '240px'" class="sidebar" :class="{ collapsed: sidebarCollapsed }">
          <el-menu
            :default-active="activeMenu"
            class="sidebar-menu"
            :collapse="sidebarCollapsed"
            background-color="#001529"
            text-color="#fff"
            active-text-color="#409EFF"
          >
            <el-menu-item index="courses" @click="navigate('courses')">
              <el-icon><i-ep-menu /></el-icon>
              <template #title>课程管理</template>
            </el-menu-item>
            <el-menu-item index="grades" @click="navigate('grades')">
              <el-icon><i-ep-data-analysis /></el-icon>
              <template #title>成绩管理</template>
            </el-menu-item>
            <el-menu-item index="users" @click="navigate('users')">
              <el-icon><i-ep-user /></el-icon>
              <template #title>用户管理</template>
            </el-menu-item>
            <el-menu-item index="notifications" @click="navigate('notifications')">
              <el-icon><i-ep-notification /></el-icon>
              <template #title>通知公告</template>
            </el-menu-item>
            <el-menu-item index="activities" @click="navigate('activities')">
              <el-icon><i-ep-date /></el-icon>
              <template #title>活动管理</template>
            </el-menu-item>
            <el-menu-item index="resources" @click="navigate('resources')">
              <el-icon><i-ep-document /></el-icon>
              <template #title>资源管理</template>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main class="main-content">
          <!-- 面包屑导航 -->
          <el-breadcrumb class="breadcrumb" separator="/">
            <el-breadcrumb-item>首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ menuMap[activeMenu] }}</el-breadcrumb-item>
          </el-breadcrumb>

          <!-- 课程管理 -->
          <div v-if="activeMenu === 'courses'" class="content-section">
            <div class="section-header">
              <h2 class="section-title">课程列表</h2>
              <el-button type="primary" @click="dialogVisible = true" class="add-button">
                <el-icon><i-ep-plus /></el-icon> 添加课程
              </el-button>
            </div>
            <el-card class="content-card" shadow="hover">
              <el-table :data="courses" style="width: 100%" stripe border>
                <el-table-column prop="id" label="ID" width="80" align="center"></el-table-column>
                <el-table-column prop="courseName" label="课程名称"></el-table-column>
                <el-table-column prop="courseCode" label="课程代码"></el-table-column>
                <el-table-column prop="credit" label="学分" width="100" align="center"></el-table-column>
                <el-table-column label="操作" width="180" align="center">
                  <template #default="scope">
                    <el-button type="primary" size="small" @click="editCourse(scope.row)" class="table-button">
                      <el-icon><i-ep-edit /></el-icon> 编辑
                    </el-button>
                    <el-button type="danger" size="small" @click="deleteCourse(scope.row.id)" class="table-button">
                      <el-icon><i-ep-delete /></el-icon> 删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </div>

          <!-- 成绩管理 -->
          <div v-if="activeMenu === 'grades'" class="content-section">
            <div class="section-header">
              <h2 class="section-title">成绩管理</h2>
              <el-button type="primary" @click="gradeDialogVisible = true" class="add-button">
                <el-icon><i-ep-plus /></el-icon> 添加成绩
              </el-button>
            </div>
            <el-card class="content-card" shadow="hover">
              <el-table :data="grades" style="width: 100%" stripe border>
                <el-table-column prop="id" label="ID" width="80" align="center"></el-table-column>
                <el-table-column prop="studentId" label="学生ID" width="120" align="center"></el-table-column>
                <el-table-column prop="courseId" label="课程ID" width="120" align="center"></el-table-column>
                <el-table-column prop="score" label="成绩" width="100" align="center">
                  <template #default="scope">
                    <span :class="{ 'score-high': scope.row.score >= 85, 'score-medium': scope.row.score >= 60 && scope.row.score < 85, 'score-low': scope.row.score < 60 }">
                      {{ scope.row.score }}
                    </span>
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="180" align="center">
                  <template #default="scope">
                    <el-button type="primary" size="small" @click="editGrade(scope.row)" class="table-button">
                      <el-icon><i-ep-edit /></el-icon> 编辑
                    </el-button>
                    <el-button type="danger" size="small" @click="deleteGrade(scope.row.id)" class="table-button">
                      <el-icon><i-ep-delete /></el-icon> 删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </div>

          <!-- 用户管理 -->
          <div v-if="activeMenu === 'users'" class="content-section">
            <div class="section-header">
              <h2 class="section-title">用户管理</h2>
              <el-button type="primary" @click="userDialogVisible = true" class="add-button">
                <el-icon><i-ep-plus /></el-icon> 添加用户
              </el-button>
            </div>
            <el-card class="content-card" shadow="hover">
              <el-table :data="users" style="width: 100%" stripe border>
                <el-table-column prop="id" label="ID" width="80" align="center"></el-table-column>
                <el-table-column prop="username" label="用户名"></el-table-column>
                <el-table-column prop="name" label="姓名"></el-table-column>
                <el-table-column prop="role" label="角色" width="120" align="center">
                  <template #default="scope">
                    <el-tag :type="roleTypeMap[scope.row.role]">{{ roleMap[scope.row.role] }}</el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="email" label="邮箱"></el-table-column>
                <el-table-column prop="phone" label="电话" width="150"></el-table-column>
                <el-table-column label="操作" width="120" align="center">
                  <template #default="scope">
                    <el-button type="primary" size="small" @click="editUser(scope.row)" class="table-button">
                      <el-icon><i-ep-edit /></el-icon> 编辑
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </div>

          <!-- 通知公告 -->
          <div v-if="activeMenu === 'notifications'" class="content-section">
            <div class="section-header">
              <h2 class="section-title">通知公告</h2>
              <el-button type="primary" class="add-button">
                <el-icon><i-ep-plus /></el-icon> 发布通知
              </el-button>
            </div>
            <el-card class="content-card" shadow="hover">
              <el-list>
                <el-list-item v-for="item in notifications" :key="item.id" class="notification-item">
                  <template #prefix>
                    <el-icon class="notification-icon"><i-ep-bell /></el-icon>
                  </template>
                  <template #title>
                    <div class="notification-title">
                      <span>{{ item.title }}</span>
                      <el-tag size="small" :type="item.type">
                        {{ item.type === 'info' ? '信息' : item.type === 'warning' ? '警告' : '重要' }}
                      </el-tag>
                    </div>
                  </template>
                  <template #subtitle>{{ item.content }}</template>
                  <template #extra>
                    <span class="notification-time">{{ item.time }}</span>
                  </template>
                </el-list-item>
              </el-list>
            </el-card>
          </div>

          <!-- 活动管理 -->
          <div v-if="activeMenu === 'activities'" class="content-section">
            <div class="section-header">
              <h2 class="section-title">活动管理</h2>
              <el-button type="primary" class="add-button">
                <el-icon><i-ep-plus /></el-icon> 创建活动
              </el-button>
            </div>
            <el-row :gutter="20">
              <el-col :span="8" v-for="item in activities" :key="item.id">
                <el-card class="activity-card" shadow="hover">
                  <template #header>
                    <div class="activity-header">
                      <h3 class="activity-title">{{ item.title }}</h3>
                      <el-tag size="small" :type="item.status === 'ongoing' ? 'success' : 'info'">{{ item.status === 'ongoing' ? '进行中' : '已结束' }}</el-tag>
                    </div>
                  </template>
                  <div class="activity-content">
                    <p class="activity-description">{{ item.description }}</p>
                    <div class="activity-info">
                      <div class="info-item">
                        <el-icon><i-ep-date /></el-icon>
                        <span>{{ item.date }}</span>
                      </div>
                      <div class="info-item">
                        <el-icon><i-ep-location /></el-icon>
                        <span>{{ item.location }}</span>
                      </div>
                      <div class="info-item">
                        <el-icon><i-ep-user /></el-icon>
                        <span>参与人数: {{ item.participants }}</span>
                      </div>
                    </div>
                  </div>
                  <div class="activity-footer">
                    <el-button type="primary" size="small" class="activity-button">查看详情</el-button>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </div>

          <!-- 资源管理 -->
          <div v-if="activeMenu === 'resources'" class="content-section">
            <div class="section-header">
              <h2 class="section-title">资源管理</h2>
              <el-button type="primary" class="add-button">
                <el-icon><i-ep-upload /></el-icon> 上传资源
              </el-button>
            </div>
            <el-card class="content-card" shadow="hover">
              <el-upload
                class="upload-demo"
                action="#"
                :on-preview="handlePreview"
                :on-remove="handleRemove"
                :file-list="fileList"
                multiple
                :limit="3"
                :on-exceed="handleExceed"
              >
                <el-button type="primary"><el-icon><i-ep-upload /></el-icon> 点击上传</el-button>
                <template #tip>
                  <div class="el-upload__tip">
                    只能上传 jpg/png 文件，且不超过 500kb
                  </div>
                </template>
              </el-upload>
              <el-table :data="resources" style="width: 100%" stripe border>
                <el-table-column prop="id" label="ID" width="80" align="center"></el-table-column>
                <el-table-column prop="name" label="资源名称"></el-table-column>
                <el-table-column prop="type" label="类型" width="120" align="center"></el-table-column>
                <el-table-column prop="size" label="大小" width="100" align="center"></el-table-column>
                <el-table-column prop="uploadTime" label="上传时间"></el-table-column>
                <el-table-column label="操作" width="150" align="center">
                  <template #default="scope">
                    <el-button type="primary" size="small" class="table-button">
                      <el-icon><i-ep-download /></el-icon> 下载
                    </el-button>
                    <el-button type="danger" size="small" class="table-button">
                      <el-icon><i-ep-delete /></el-icon> 删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </div>
        </el-main>
      </el-container>
    </el-container>

    <!-- 课程对话框 -->
    <el-dialog v-model="dialogVisible" title="添加课程" width="500px" :close-on-click-modal="false">
      <el-form :model="courseForm" :rules="courseRules" ref="courseFormRef" label-width="100px">
        <el-form-item label="课程名称" prop="courseName">
          <el-input v-model="courseForm.courseName" placeholder="请输入课程名称" size="large"></el-input>
        </el-form-item>
        <el-form-item label="课程代码" prop="courseCode">
          <el-input v-model="courseForm.courseCode" placeholder="请输入课程代码" size="large"></el-input>
        </el-form-item>
        <el-form-item label="教师ID" prop="teacherId">
          <el-input v-model="courseForm.teacherId" type="number" placeholder="请输入教师ID" size="large"></el-input>
        </el-form-item>
        <el-form-item label="学分" prop="credit">
          <el-input v-model="courseForm.credit" type="number" placeholder="请输入学分" size="large"></el-input>
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="courseForm.description" type="textarea" placeholder="请输入课程描述" :rows="3" size="large"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveCourse">保存</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 成绩对话框 -->
    <el-dialog v-model="gradeDialogVisible" title="添加成绩" width="400px" :close-on-click-modal="false">
      <el-form :model="gradeForm" :rules="gradeRules" ref="gradeFormRef" label-width="100px">
        <el-form-item label="学生ID" prop="studentId">
          <el-input v-model="gradeForm.studentId" type="number" placeholder="请输入学生ID" size="large"></el-input>
        </el-form-item>
        <el-form-item label="课程ID" prop="courseId">
          <el-input v-model="gradeForm.courseId" type="number" placeholder="请输入课程ID" size="large"></el-input>
        </el-form-item>
        <el-form-item label="成绩" prop="score">
          <el-input v-model="gradeForm.score" type="number" placeholder="请输入成绩" size="large"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="gradeDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveGrade">保存</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 用户对话框 -->
    <el-dialog v-model="userDialogVisible" title="添加用户" width="500px" :close-on-click-modal="false">
      <el-form :model="userForm" :rules="userRules" ref="userFormRef" label-width="100px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="userForm.username" placeholder="请输入用户名" size="large"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="userForm.password" type="password" placeholder="请输入密码" size="large"></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="userForm.name" placeholder="请输入姓名" size="large"></el-input>
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-select v-model="userForm.role" placeholder="请选择角色" size="large">
            <el-option label="学生" value="student"></el-option>
            <el-option label="教师" value="teacher"></el-option>
            <el-option label="管理员" value="admin"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="userForm.email" placeholder="请输入邮箱" size="large"></el-input>
        </el-form-item>
        <el-form-item label="电话">
          <el-input v-model="userForm.phone" placeholder="请输入电话" size="large"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="userDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveUser">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Home',
  data() {
    return {
      user: JSON.parse(localStorage.getItem('user')),
      userAvatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=user%20avatar%20icon&image_size=square',
      activeMenu: 'courses',
      sidebarCollapsed: false,
      dialogVisible: false,
      gradeDialogVisible: false,
      userDialogVisible: false,
      courses: [],
      grades: [],
      users: [],
      notifications: [
        { id: 1, title: '系统更新通知', content: '校园业务服务系统将于本周末进行系统更新，届时系统将暂时无法访问。', type: 'info', time: '2026-04-01 10:00' },
        { id: 2, title: '期中考试安排', content: '2026年春季学期期中考试将于4月15日开始，请各位同学做好准备。', type: 'warning', time: '2026-04-02 14:30' },
        { id: 3, title: '奖学金申请截止', content: '2026年春季学期奖学金申请将于4月10日截止，请符合条件的同学及时申请。', type: 'danger', time: '2026-04-03 09:00' }
      ],
      activities: [
        { id: 1, title: '校园文化节', description: '丰富多彩的校园文化活动，包括音乐、舞蹈、戏剧等表演。', date: '2026-04-10', location: '学校大礼堂', participants: 500, status: 'ongoing' },
        { id: 2, title: '科技展览', description: '展示学生科技创新成果的展览活动。', date: '2026-04-05', location: '科技楼', participants: 300, status: 'ongoing' },
        { id: 3, title: '春季运动会', description: '一年一度的春季运动会，包括田径、球类等项目。', date: '2026-03-20', location: '操场', participants: 800, status: 'ended' }
      ],
      resources: [
        { id: 1, name: '高等数学课件', type: 'PPT', size: '2.5MB', uploadTime: '2026-03-25 14:20' },
        { id: 2, name: '大学英语听力材料', type: 'MP3', size: '15MB', uploadTime: '2026-03-28 09:15' },
        { id: 3, name: '计算机基础实验指导', type: 'PDF', size: '1.8MB', uploadTime: '2026-04-01 16:40' }
      ],
      fileList: [],
      courseForm: {
        courseName: '',
        courseCode: '',
        teacherId: '',
        credit: '',
        description: ''
      },
      courseRules: {
        courseName: [
          { required: true, message: '请输入课程名称', trigger: 'blur' }
        ],
        courseCode: [
          { required: true, message: '请输入课程代码', trigger: 'blur' }
        ]
      },
      gradeForm: {
        studentId: '',
        courseId: '',
        score: ''
      },
      gradeRules: {
        studentId: [
          { required: true, message: '请输入学生ID', trigger: 'blur' }
        ],
        courseId: [
          { required: true, message: '请输入课程ID', trigger: 'blur' }
        ],
        score: [
          { required: true, message: '请输入成绩', trigger: 'blur' }
        ]
      },
      userForm: {
        username: '',
        password: '',
        name: '',
        role: 'student',
        email: '',
        phone: ''
      },
      userRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        role: [
          { required: true, message: '请选择角色', trigger: 'blur' }
        ]
      },
      menuMap: {
        courses: '课程管理',
        grades: '成绩管理',
        users: '用户管理',
        notifications: '通知公告',
        activities: '活动管理',
        resources: '资源管理'
      },
      roleMap: {
        admin: '管理员',
        teacher: '教师',
        student: '学生'
      },
      roleTypeMap: {
        admin: 'danger',
        teacher: 'primary',
        student: 'success'
      }
    }
  },
  mounted() {
    this.loadCourses()
    this.loadGrades()
    this.loadUsers()
  },
  methods: {
    navigate(menu) {
      this.activeMenu = menu
    },
    toggleSidebar() {
      this.sidebarCollapsed = !this.sidebarCollapsed
    },
    logout() {
      localStorage.removeItem('user')
      this.$router.push('/login')
    },
    loadCourses() {
      // 模拟数据
      this.courses = [
        { id: 1, courseName: '高等数学', courseCode: 'MATH101', teacherId: 1, credit: 4, description: '高等数学基础课程' },
        { id: 2, courseName: '大学英语', courseCode: 'ENGL101', teacherId: 2, credit: 4, description: '大学英语基础课程' },
        { id: 3, courseName: '计算机基础', courseCode: 'COMP101', teacherId: 3, credit: 3, description: '计算机基础知识课程' },
        { id: 4, courseName: '大学物理', courseCode: 'PHYS101', teacherId: 4, credit: 4, description: '大学物理基础课程' }
      ]
    },
    loadGrades() {
      // 模拟数据
      this.grades = [
        { id: 1, studentId: 1, courseId: 1, score: 85 },
        { id: 2, studentId: 1, courseId: 2, score: 90 },
        { id: 3, studentId: 2, courseId: 1, score: 78 },
        { id: 4, studentId: 2, courseId: 2, score: 82 },
        { id: 5, studentId: 3, courseId: 1, score: 92 },
        { id: 6, studentId: 3, courseId: 2, score: 88 }
      ]
    },
    loadUsers() {
      // 模拟数据
      this.users = [
        { id: 1, username: 'admin', name: '管理员', role: 'admin', email: 'admin@campus.com', phone: '13800138000' },
        { id: 2, username: 'student1', name: '学生1', role: 'student', email: 'student1@campus.com', phone: '13800138001' },
        { id: 3, username: 'teacher1', name: '教师1', role: 'teacher', email: 'teacher1@campus.com', phone: '13800138002' },
        { id: 4, username: 'student2', name: '学生2', role: 'student', email: 'student2@campus.com', phone: '13800138003' },
        { id: 5, username: 'teacher2', name: '教师2', role: 'teacher', email: 'teacher2@campus.com', phone: '13800138004' }
      ]
    },
    saveCourse() {
      this.$refs.courseFormRef.validate((valid) => {
        if (valid) {
          // 模拟保存
          this.courses.push({ ...this.courseForm, id: this.courses.length + 1 })
          this.dialogVisible = false
          this.$message.success('课程添加成功')
        }
      })
    },
    editCourse(row) {
      this.courseForm = { ...row }
      this.dialogVisible = true
    },
    deleteCourse(id) {
      this.$confirm('确定要删除这门课程吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.courses = this.courses.filter(item => item.id !== id)
        this.$message.success('删除成功')
      })
    },
    saveGrade() {
      this.$refs.gradeFormRef.validate((valid) => {
        if (valid) {
          // 模拟保存
          this.grades.push({ ...this.gradeForm, id: this.grades.length + 1 })
          this.gradeDialogVisible = false
          this.$message.success('成绩添加成功')
        }
      })
    },
    editGrade(row) {
      this.gradeForm = { ...row }
      this.gradeDialogVisible = true
    },
    deleteGrade(id) {
      this.$confirm('确定要删除这条成绩吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.grades = this.grades.filter(item => item.id !== id)
        this.$message.success('删除成功')
      })
    },
    saveUser() {
      this.$refs.userFormRef.validate((valid) => {
        if (valid) {
          // 模拟保存
          this.users.push({ ...this.userForm, id: this.users.length + 1 })
          this.userDialogVisible = false
          this.$message.success('用户添加成功')
        }
      })
    },
    editUser(row) {
      this.userForm = { ...row }
      this.userDialogVisible = true
    },
    handlePreview(file) {
      console.log('预览文件:', file)
    },
    handleRemove(file, fileList) {
      console.log('移除文件:', file, fileList)
    },
    handleExceed(files, fileList) {
      this.$message.warning(`当前限制选择 3 个文件，本次选择了 ${files.length} 个文件，共选择了 ${files.length + fileList.length} 个文件`)
    }
  }
}
</script>

<style scoped>
.home-container {
  height: 100vh;
  background-color: #f0f2f5;
}

.container {
  height: 100%;
}

.header {
  background-color: #ffffff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  z-index: 100;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.menu-toggle {
  font-size: 20px;
  margin-right: 8px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 8px;
}

.logo-icon {
  font-size: 24px;
  color: #409EFF;
}

.logo-text {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-dropdown {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 4px;
  transition: all 0.3s ease;
}

.user-dropdown:hover {
  background-color: #f5f7fa;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
}

.arrow-icon {
  font-size: 12px;
}

.sidebar {
  background-color: #001529;
  transition: all 0.3s ease;
}

.sidebar.collapsed {
  width: 64px !important;
}

.sidebar-menu {
  border-right: none;
  height: 100%;
}

.main-container {
  height: calc(100vh - 60px);
}

.main-content {
  padding: 24px;
  overflow-y: auto;
  background-color: #f0f2f5;
}

.breadcrumb {
  margin-bottom: 24px;
}

.content-section {
  margin-bottom: 24px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.section-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}

.add-button {
  display: flex;
  align-items: center;
  gap: 4px;
}

.content-card {
  border-radius: 8px;
  overflow: hidden;
  animation: slideIn 0.5s ease-out;
}

.table-button {
  margin-right: 8px;
}

.score-high {
  color: #67c23a;
  font-weight: 500;
}

.score-medium {
  color: #e6a23c;
  font-weight: 500;
}

.score-low {
  color: #f56c6c;
  font-weight: 500;
}

.notification-item {
  border-bottom: 1px solid #f0f2f5;
  padding: 16px 0;
}

.notification-item:last-child {
  border-bottom: none;
}

.notification-icon {
  font-size: 24px;
  color: #409EFF;
  margin-right: 16px;
}

.notification-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.notification-time {
  font-size: 12px;
  color: #909399;
}

.activity-card {
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s ease;
  height: 100%;
}

.activity-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.1);
}

.activity-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.activity-title {
  font-size: 16px;
  font-weight: 600;
  margin: 0;
}

.activity-content {
  margin: 16px 0;
}

.activity-description {
  margin-bottom: 16px;
  color: #606266;
  line-height: 1.5;
}

.activity-info {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #909399;
}

.activity-footer {
  margin-top: 16px;
  text-align: right;
}

.activity-button {
  width: 100%;
}

.upload-demo {
  margin-bottom: 24px;
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .main-content {
    padding: 16px;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  
  .add-button {
    align-self: stretch;
  }
  
  .el-col {
    flex: 1;
    max-width: 100%;
  }
}
</style>