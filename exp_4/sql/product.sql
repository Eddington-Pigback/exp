-- 创建商品表
CREATE TABLE IF NOT EXISTS `product` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `pname` varchar(100) COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `description` varchar(500) COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '商品描述',
  `price` decimal(10,2) NOT NULL COMMENT '商品价格',
  `imgpath` varchar(255) COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '图片路径',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 插入示例数据
INSERT INTO `product` (`pname`, `description`, `price`, `imgpath`) VALUES
('棒球帽', '时尚百搭，遮阳防晒', 59.00, 'images/bqm.png'),
('衬衫', '商务休闲，舒适透气', 199.00, 'images/cs.png'),
('连衣裙', '优雅气质，约会首选', 299.00, 'images/lyq.jpg'),
('墨镜', '潮流时尚，防晒护眼', 149.00, 'images/mj.png'),
('皮鞋', '精致工艺，商务必备', 399.00, 'images/px.jpg'),
('T恤', '简约舒适，日常百搭', 89.00, 'images/tx.png'),
('羽绒服', '保暖舒适，冬季优选', 599.00, 'images/ydx.jpg'),
('遮阳帽', '轻便折叠，出行必备', 79.00, 'images/zym.png');
