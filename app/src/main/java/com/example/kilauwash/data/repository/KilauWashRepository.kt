package com.kilauwash.membership.data.repository

import com.kilauwash.membership.data.dao.MemberDao
import com.kilauwash.membership.data.dao.RewardDao
import com.kilauwash.membership.data.dao.TransactionDao
import com.kilauwash.membership.data.entity.Member
import com.kilauwash.membership.data.entity.Reward
import com.kilauwash.membership.data.entity.Transaction
import com.kilauwash.membership.util.PointCalculator
import kotlinx.coroutines.flow.Flow

class KilauWashRepository(
    private val memberDao: MemberDao,
    private val transactionDao: TransactionDao,
    private val rewardDao: RewardDao
) {

    // Member
    suspend fun register(name: String, email: String, phone: String): Long {
        val newId = memberDao.insert(
            Member(name = name, email = email, phone = phone)
        )
        val memberNumber = "MBR%05d".format(newId)
        memberDao.getMemberById(newId)?.let {
            memberDao.update(it.copy(memberNumber = memberNumber))
        }
        return newId
    }

    suspend fun isEmailRegistered(email: String): Boolean =
        memberDao.countByEmail(email) > 0

    suspend fun login(email: String): Member? = memberDao.getMemberByEmail(email)

    fun observeMember(id: Long): Flow<Member?> = memberDao.observeMember(id)

    suspend fun updateMember(member: Member) = memberDao.update(member)

    //Transaction
    suspend fun addTransaction(memberId: Long, amount: Long, serviceName: String): Int {
        val points = PointCalculator.calculate(amount)
        transactionDao.insert(
            Transaction(
                memberId = memberId,
                serviceName = serviceName,
                amount = amount,
                pointsEarned = points
            )
        )
        memberDao.getMemberById(memberId)?.let { member ->
            memberDao.update(member.copy(totalPoints = member.totalPoints + points))
        }
        return points
    }

    fun observeTransactions(memberId: Long): Flow<List<Transaction>> =
        transactionDao.observeTransactions(memberId)

    // Reward
    fun observeRewards(): Flow<List<Reward>> = rewardDao.observeRewards()
    suspend fun redeem(memberId: Long, reward: Reward): Boolean {
        val member = memberDao.getMemberById(memberId) ?: return false
        if (member.totalPoints < reward.pointCost) return false
        memberDao.update(member.copy(totalPoints = member.totalPoints - reward.pointCost))
        return true
    }
}
