package jp.naotnoguchi.np01.dto

import jp.naotnoguchi.np01.model.*

class EntityDTOConverter {
    fun convertUserDTO(user: User) =
        UserDTO(
            id = user.id,
            username = user.username,
            displayName = user.displayName,
            job = user.job,
            location = user.location,
            introduction = user.introduction,
            profileImageUrl = user.profileImageUrl,
            isDeleted = user.isDeleted,
            createdDate = user.createdDate,
            lastModifiedDate = user.lastModifiedDate,
            likeCount = 0,
            followCount = user.followees.size,
            followerCount = user.followers.size
        )

    fun convertQuestionCategoryDTO(category: QuestionCategory) =
        QuestionCategoryDTO(
            id = category.id,
            categoryName = category.categoryName,
            sortNumber = category.sortNumber
        )

    fun convertQuestionSubCategoryDTO(subCategory: QuestionSubCategory) =
        QuestionSubCategoryDTO(
            id = subCategory.id,
            subCategoryName = subCategory.subCategoryName,
            sortNumber = subCategory.sortNumber
        )

    fun convertQuestionCategoryWithSubCategoryDTO(category: QuestionCategory) =
        QuestionCategoryWithSubCategoryDTO(
            id = category.id,
            categoryName = category.categoryName,
            sortNumber = category.sortNumber,
            subCategories = category.questionSubCategories.map { convertQuestionSubCategoryDTO(it) }
        )

    fun convertHashtagDTO(hashtag: Hashtag) =
        HashtagDTO(
            id = hashtag.id,
            hashtagName = hashtag.hashtagName
        )

    fun convertQuestionDTO(question: Question) =
        QuestionDTO(
            id = question.id,
            title = question.title,
            description = question.description,
            imageUrls = question.imageUrls,
            createdDate = question.createdDate,
            lastModifiedDate = question.lastModifiedDate,
            user = convertUserDTO(question.user),
            category = convertQuestionCategoryDTO(question.category),
            subCategory = convertQuestionSubCategoryDTO(question.subCategory),
            hashtags = question.hashtags.map { convertHashtagDTO(it) },
            status = question.status,
            isVisible = question.isVisible,
            answerCount = question.answers.size.toLong(),
            bookmarkCount = question.bookmarks.size.toLong(),
            bookmarked = false
        )

    fun convertAnswerDTO(answer: Answer) =
        AnswerDTO(
            id = answer.id,
            description = answer.description,
            imageUrls = answer.imageUrls,
            createdDate = answer.createdDate,
            user = convertUserDTO(answer.user),
            likeCount = answer.likes.size.toLong(),
            liked = false
        )

    fun convertBookmarkDTO(bookmark: Bookmark) =
        BookmarkDTO(
            id = bookmark.id,
            createdDate = bookmark.createdDate,
            lastModifiedDate = bookmark.lastModifiedDate,
            question = convertQuestionDTO(bookmark.question)
        )

    fun convertCareerDTO(career: Career) =
        CareerDTO(
            id = career.id,
            category = career.category,
            title = career.title,
            subTitle = career.subTitle,
            roleName = career.roleName,
            comment = career.comment,
            termFrom = career.termFrom,
            termTo = career.termTo
        )

    fun convertSkillDTO(skill: Skill) =
        SkillDTO(
            id = skill.id,
            skillName = skill.skillName,
            sortNumber = skill.sortNumber
        )

    fun convertSkillSubCategoryDTO(subCategory: SkillSubCategory) =
        SkillSubCategoryDTO(
            id = subCategory.id,
            subCategoryName = subCategory.subCategoryName,
            sortNumber = subCategory.sortNumber,
            skills = subCategory.skills.map { convertSkillDTO(it) }
        )

    fun convertSkillCategoryDTO(category: SkillCategory) =
        SkillCategoryDTO(
            id = category.id,
            categoryName = category.categoryName,
            sortNumber = category.sortNumber,
            subCategories = category.subCategories.map { convertSkillSubCategoryDTO(it) }
        )

    fun convertUserSkillDTO(userSkill: UserSkill) =
        UserSkillDTO(
            id = userSkill.id,
            categoryId = userSkill.skill.subCategory.category.id,
            categoryName = userSkill.skill.subCategory.category.categoryName,
            categorySortNumber = userSkill.skill.subCategory.category.sortNumber,
            subCategoryId = userSkill.skill.subCategory.id,
            subCategoryName = userSkill.skill.subCategory.subCategoryName,
            subCategorySortNumber = userSkill.skill.subCategory.sortNumber,
            skillId = userSkill.skill.id,
            skillName = userSkill.skill.skillName,
            skillSortNumber = userSkill.skill.sortNumber,
            comment = userSkill.comment
        )

    fun convertMessageDTO(message: Message) =
        MessageDTO(
            id = message.id,
            sender = convertUserDTO(message.sender),
            receiver = convertUserDTO(message.receiver),
            content = message.content,
            createdDate = message.createdDate
        )
}
